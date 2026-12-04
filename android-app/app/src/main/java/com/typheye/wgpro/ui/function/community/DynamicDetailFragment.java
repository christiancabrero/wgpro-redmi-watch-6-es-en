package com.typheye.wgpro.ui.function.community;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.RelativeCornerSize;
import com.typheye.wgpro.R;
import com.typheye.wgpro.ui.widget.WGProAlertDialogBuilder;
import com.typheye.wgpro.ui.widget.WGProBottomSheetDialog;
import com.typheye.wgpro.ui.widget.WGProProgressRunner;
import com.typheye.wgpro.ui.widget.BadgeFactory;
import com.typheye.wgpro.utils.tAccUtils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public final class DynamicDetailFragment extends Fragment {
    private String dynamicId;
    private tAccUtils account;
    private SwipeRefreshLayout refresh;
    private LinearLayout comments;
    private View empty;
    private MaterialButton likeButton, favoriteButton;
    private boolean loadedOnce, liked, favorited;
    private int likeCount, favoriteCount, pending, generation;
    private String dynamicOwnerUid = "";

    public static DynamicDetailFragment newInstance(String id) {
        return newInstance(id, false);
    }

    public static DynamicDetailFragment newInstance(String id, boolean openComment) {
        DynamicDetailFragment fragment = new DynamicDetailFragment(); Bundle args = new Bundle();
        args.putString("dynamic_id", id == null ? "" : id);
        args.putBoolean("open_comment", openComment);
        fragment.setArguments(args); return fragment;
    }

    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater,
                                                  @Nullable ViewGroup container, @Nullable Bundle state) {
        View root = inflater.inflate(R.layout.fragment_dynamic_detail, container, false);
        dynamicId = getArguments() == null ? "" : getArguments().getString("dynamic_id", "");
        account = new tAccUtils(requireContext().getApplicationContext());
        refresh = root.findViewById(R.id.dynamic_refresh); comments = root.findViewById(R.id.comment_list);
        empty = root.findViewById(R.id.comment_empty); likeButton = root.findViewById(R.id.dynamic_like_action);
        favoriteButton = root.findViewById(R.id.dynamic_favorite_action);
        View actions = root.findViewById(R.id.dynamic_actions);
        android.widget.ImageView bottomBlur = root.findViewById(R.id.dynamic_bottom_blur);
        com.typheye.wgpro.utils.BarBlurController.registerBar(requireContext(), actions);
        // 与页面容器共用同一个毛玻璃控制器：快照源换成内容滚动区（不含底栏），
        // 再追加底栏快照层——一份快照驱动顶栏+底栏，与 MainActivity 一致。
        com.typheye.wgpro.utils.BarBlurController controller =
                ((BaseSectionActivity) requireActivity()).blurController();
        if (controller != null) {
            controller.rebindSource(refresh);
            controller.addBackdrop(bottomBlur);
        } else {
            com.typheye.wgpro.utils.BarBlurController.install(requireActivity(), refresh, bottomBlur);
        }
        int actionsBaseBottom = actions.getPaddingBottom();
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            // 底栏自己吃导航栏/小窗把手内边距（沉浸 + 小窗不重合）
            int inset = com.typheye.wgpro.utils.SystemBars.bottomInsetForView(view, insets);
            actions.setPadding(actions.getPaddingLeft(), actions.getPaddingTop(),
                    actions.getPaddingRight(), actionsBaseBottom + inset);
            return insets;
        });
        androidx.core.view.ViewCompat.requestApplyInsets(root);
        // 内容底部留出底栏高度，末尾内容也能滚到底栏上方（内容从毛玻璃下穿过）
        final androidx.core.widget.NestedScrollView detailScroll =
                root.findViewById(R.id.dynamic_scroll);
        root.getViewTreeObserver().addOnGlobalLayoutListener(() -> {
            int barHeight = actions.getHeight();
            if (barHeight > 0 && detailScroll.getPaddingBottom() != barHeight) {
                detailScroll.setClipToPadding(false);
                detailScroll.setPadding(detailScroll.getPaddingLeft(), detailScroll.getPaddingTop(),
                        detailScroll.getPaddingRight(), barHeight);
            }
        });
        ((TextView) empty.findViewById(R.id.stream_empty_title)).setText(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1167));
        ((TextView) empty.findViewById(R.id.stream_empty_description)).setText(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1090));
        refresh.setOnRefreshListener(() -> load(root));
        // 进入页面即显示下拉刷新加载态
        refresh.post(() -> { if (isAdded() && refresh != null) refresh.setRefreshing(true); });
        root.findViewById(R.id.dynamic_comment_action).setOnClickListener(v -> showCommentSheet(root));
        if (getArguments() != null && getArguments().getBoolean("open_comment", false)) {
            // 从卡片「评论」按钮进来：进详情页的同时主动弹出评论输入弹窗。
            root.post(() -> { if (isAdded()) showCommentSheet(root); });
        }
        likeButton.setOnClickListener(v -> toggleLike());
        favoriteButton.setOnClickListener(v -> toggleFavorite());
        load(root); return root;
    }

    private void load(View root) {
        int request = ++generation; pending = 2;
        // 不要在这里抢先隐藏空态：评论为空时每次刷新都会「隐藏→再显示」= 闪烁
        // （空态显隐统一交给 renderComments / 错误分支处理）
        if (!loadedOnce) ((BaseSectionActivity) requireActivity()).showContentLoading();
        if (dynamicId.isEmpty()) { finishPart(request); finishPart(request); return; }
        Map<String, String> detail = new LinkedHashMap<>(); detail.put("dynamic_id", dynamicId);
        account.getV2Json("dynamic_detail2", detail, false, new tAccUtils.JsonCallback() {
            @Override public void onSuccess(@NonNull JSONObject json) { onUi(() -> {
                bind(root, json.optJSONObject("info")); finishPart(request);
            }); }
            @Override public void onError(int code, @NonNull String message) { onUi(() -> finishPart(request)); }
        });
        Map<String, String> query = new LinkedHashMap<>(detail); query.put("page", "1"); query.put("size", "50");
        account.getV2Json("dynamic_comments2", query, false, new tAccUtils.JsonCallback() {
            @Override public void onSuccess(@NonNull JSONObject json) { onUi(() -> {
                renderComments(json.optJSONArray("items")); finishPart(request);
            }); }
            @Override public void onError(int code, @NonNull String message) { onUi(() -> {
                comments.removeAllViews(); empty.setVisibility(View.VISIBLE); finishPart(request);
            }); }
        });
    }

    private void bind(View root, @Nullable JSONObject info) {
        if (info == null) return;
        if (account.isLogin() && requireContext().getSharedPreferences("history_preferences", android.content.Context.MODE_PRIVATE).getBoolean("enabled", true)) {
            Map<String, String> history = new LinkedHashMap<>();
            history.put("target_type", "dynamic"); history.put("target_key", dynamicId);
            account.postV2Json("history_record2", history, new tAccUtils.JsonCallback() {
                @Override public void onSuccess(@NonNull JSONObject ignored) { }
                @Override public void onError(int code, @NonNull String message) { }
            });
        }
        String nick = info.optString("nick", com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0076));
        dynamicOwnerUid = info.optString("uid", "");
        ((DynamicDetailActivity) requireActivity()).bindAuthor(info);
        TextView detailContent = root.findViewById(R.id.dynamic_detail_content);
        detailContent.setText(info.optString("content"));
        com.typheye.wgpro.utils.AppUtils.longPressToCopy(detailContent);
        ((TextView) root.findViewById(R.id.dynamic_detail_tail)).setText(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0300)
                + relativeTime(info.optString("created_at")));
        ((TextView) root.findViewById(R.id.dynamic_comments_title))
                .setText(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1058) + Math.max(0, info.optInt("comment_count")));
        LinearLayout mediaGrid = root.findViewById(R.id.dynamic_detail_media_grid);
        renderMediaGrid(mediaGrid, DynamicCardFactory.mediaUrls(info));
        liked = info.optBoolean("is_liked"); favorited = info.optBoolean("is_favorited");
        likeCount = info.optInt("like_count"); favoriteCount = info.optInt("collection_count");
        updateActions();
    }

    /** 动态详情附图：按数量排成 1 / 2 / 3 列宫格，而不是把图片堆在一起。点击任意一张进入预览。 */
    private void renderMediaGrid(LinearLayout grid, java.util.List<String> urls) {
        if (grid == null) return;
        grid.removeAllViews();
        if (urls == null || urls.isEmpty()) {
            grid.setVisibility(View.GONE);
            return;
        }
        grid.setVisibility(View.VISIBLE);
        int count = urls.size();
        int columns = count == 1 ? 1 : (count == 2 ? 2 : 3);
        int gap = dp(4);
        int contentWidth = getResources().getDisplayMetrics().widthPixels - dp(16) * 2 - dp(18) * 2;
        int cellWidth = Math.max(dp(60), (contentWidth - gap * (columns - 1)) / columns);
        int cellHeight = columns == 1 ? Math.min(cellWidth, dp(260)) : cellWidth;
        for (int start = 0; start < count; start += columns) {
            LinearLayout row = new LinearLayout(requireContext());
            row.setOrientation(LinearLayout.HORIZONTAL);
            for (int column = 0; column < columns; column++) {
                int index = start + column;
                View cell;
                if (index < count) {
                    ImageView image = new ImageView(requireContext());
                    image.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    image.setBackgroundResource(R.drawable.bg_app_screenshot);
                    image.setClipToOutline(true);
                    DynamicCardFactory.bindImage(requireContext(), urls.get(index), image);
                    final int position = index;
                    image.setClickable(true);
                    image.setOnClickListener(v ->
                            com.typheye.wgpro.ui.function.PreviewActivity.open(requireContext(), urls, position));
                    cell = image;
                } else {
                    cell = new View(requireContext());
                }
                LinearLayout.LayoutParams cellParams = new LinearLayout.LayoutParams(cellWidth, cellHeight);
                if (column > 0) cellParams.setMarginStart(gap);
                row.addView(cell, cellParams);
            }
            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(-1, -2);
            if (start > 0) rowParams.topMargin = gap;
            grid.addView(row, rowParams);
        }
    }

    private void renderComments(@Nullable JSONArray items) {
        comments.removeAllViews();
        int added = 0;
        if (items != null) for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.optJSONObject(i); if (item == null) continue;
            if (added++ > 0) comments.addView(commentDivider());
            comments.addView(comment(item));
        }
        empty.setVisibility(comments.getChildCount() == 0 ? View.VISIBLE : View.GONE);
    }

    /** 评论之间的分割线：左侧让开头像宽度（36dp + 10dp），仿 B 站。 */
    private View commentDivider() {
        View line = new View(requireContext());
        line.setBackgroundColor(com.typheye.wgpro.ui.widget.WGProColors.of(requireContext(), R.color.outline_soft));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(1));
        params.setMarginStart(dp(50));
        params.bottomMargin = dp(2);
        line.setLayoutParams(params);
        return line;
    }

    private View comment(JSONObject item) {
        LinearLayout row = new LinearLayout(requireContext()); row.setGravity(android.view.Gravity.TOP);
        LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(-1, -2);
        rowParams.bottomMargin = dp(10); rowParams.topMargin = dp(3);
        row.setLayoutParams(rowParams);
        FrameLayout avatarBox = new FrameLayout(requireContext());
        TextView initial = text(first(item.optString("nick", com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0888))), 14, true, R.color.brand_on_soft);
        initial.setGravity(android.view.Gravity.CENTER); initial.setBackgroundResource(R.drawable.bg_avatar_placeholder_circle);
        avatarBox.addView(initial, new FrameLayout.LayoutParams(-1, -1));
        ShapeableImageView avatar = new ShapeableImageView(requireContext()); avatar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        avatar.setVisibility(View.GONE); avatar.setShapeAppearanceModel(avatar.getShapeAppearanceModel().toBuilder()
                .setAllCornerSizes(new RelativeCornerSize(0.5f)).build());
        avatarBox.addView(avatar, new FrameLayout.LayoutParams(-1, -1));
        row.addView(avatarBox, new LinearLayout.LayoutParams(dp(40), dp(40)));
        BadgeFactory.bind(requireContext(), item, avatarBox,
                com.typheye.wgpro.ui.widget.WGProColors.of(requireContext(), R.color.surface_page));
        DynamicCardFactory.bindAvatar(requireContext(), item.optString("uid"), item.optString("avatar_url"), avatar, initial);

        // B 站式评论卡：左侧头像，右侧依次「昵称 / 评论正文 / 发布时间」（正文不再套灰底气泡）
        LinearLayout right = new LinearLayout(requireContext()); right.setOrientation(LinearLayout.VERTICAL);
        TextView authorName = text(item.optString("nick", com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0888)), 13, true, R.color.text_secondary);
        authorName.setPadding(0, dp(1), 0, 0);   // 清掉 text() 的 3dp 内边距，只留 1dp（顶部齐平 + 光学重心）
        authorName.setSingleLine(true);
        authorName.setEllipsize(android.text.TextUtils.TruncateAt.END);
        right.addView(authorName);
        TextView commentBody = text(item.optString("content"), 15, false, R.color.text_primary);
        commentBody.setLineSpacing(0f, 1.12f);
        commentBody.setMaxLines(4);
        commentBody.setEllipsize(android.text.TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams bodyParams = new LinearLayout.LayoutParams(-1, -2); bodyParams.topMargin = dp(5);
        right.addView(commentBody, bodyParams);
        // 底部一行：左「发布于 xxx」，右「展开 / 折叠」（12sp，和发布时间同号；短评论不显示）
        LinearLayout footer = new LinearLayout(requireContext());
        footer.setGravity(android.view.Gravity.CENTER_VERTICAL);
        TextView commentTime = text(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0300) + DynamicCardFactory.relativeTime(item.optString("created_at")),
                12, false, R.color.text_secondary);
        footer.addView(commentTime, new LinearLayout.LayoutParams(0, -2, 1f));
        TextView toggle = text(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0425), 12, false, R.color.brand_primary);
        toggle.setVisibility(View.GONE);
        footer.addView(toggle, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(-1, -2); footerParams.topMargin = dp(5);
        right.addView(footer, footerParams);
        final boolean[] expanded = {false};
        toggle.setOnClickListener(v -> {
            expanded[0] = !expanded[0];
            commentBody.setMaxLines(expanded[0] ? Integer.MAX_VALUE : 4);
            commentBody.setEllipsize(expanded[0] ? null : android.text.TextUtils.TruncateAt.END);
            toggle.setText(expanded[0] ? com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0552) : com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0425));
        });
        commentBody.post(() -> {
            android.text.Layout layout = commentBody.getLayout();
            boolean clipped = layout != null && layout.getLineCount() > 0
                    && layout.getEllipsisCount(layout.getLineCount() - 1) > 0;
            toggle.setVisibility(clipped ? View.VISIBLE : View.GONE);
        });
        LinearLayout.LayoutParams rightParams = new LinearLayout.LayoutParams(0, -2, 1f); rightParams.setMarginStart(dp(10));
        row.addView(right, rightParams);
        row.setLongClickable(true);
        row.setOnLongClickListener(v -> {
            showCommentMenu(item);
            return true;
        });
        String uid = item.optString("uid", "");
        View.OnClickListener openUser = v -> { if (!uid.isEmpty()) startActivity(new android.content.Intent(
                requireContext(), com.typheye.wgpro.ui.function.account.UserDetailActivity.class)
                .putExtra(com.typheye.wgpro.ui.function.account.UserDetailActivity.EXTRA_TARGET_UID, uid)); };
        avatarBox.setOnClickListener(openUser); authorName.setOnClickListener(openUser);
        return row;
    }

    private void showCommentSheet(View root) {
        View content = getLayoutInflater().inflate(R.layout.dialog_edittext, null, false);
        TextInputLayout layout = content.findViewById(R.id.textInputLayout);
        TextInputEditText input = content.findViewById(R.id.editText);
        layout.setHint(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1061)); input.setSingleLine(false); input.setMaxLines(5);
        input.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        new WGProAlertDialogBuilder(requireContext()).setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1268)).setView(content)
                .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1413), null).setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1282), (dialog, which) -> {
                    String value = input.getText() == null ? "" : input.getText().toString().trim();
                    if (!value.isEmpty()) sendComment(root, value);
                }).show();
    }

    private void sendComment(View root, String value) {
        Map<String, String> fields = new LinkedHashMap<>(); fields.put("dynamic_id", dynamicId);
        fields.put("parent_id", "0"); fields.put("content", value);
        account.postV2Json("dynamic_comment_create2", fields, new tAccUtils.JsonCallback() {
            @Override public void onSuccess(@NonNull JSONObject json) { onUi(() -> load(root)); }
            @Override public void onError(int code, @NonNull String message) { onUi(() -> showError(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1062), message)); }
        });
    }

    private void showCommentMenu(JSONObject item) {
        if (!isAdded()) return;
        boolean mine = item.optBoolean("is_self")
                || account.getUid().equals(item.optString("uid"));
        boolean dynamicOwner = !dynamicOwnerUid.isEmpty()
                && dynamicOwnerUid.equals(account.getUid());
        boolean canDelete = mine || dynamicOwner;
        java.util.ArrayList<CharSequence> menu = new java.util.ArrayList<>();
        menu.add(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1067));
        menu.add(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0351));
        if (!mine) menu.add(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0148));
        if (canDelete) menu.add(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0568));
        CharSequence[] actions = menu.toArray(new CharSequence[0]);
        new WGProAlertDialogBuilder(requireContext())
                .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1064)).setItems(actions, (dialog, which) -> {
                    String action = actions[which].toString();
                    if (com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1067).equals(action)) showCommentDetail(item);
                    else if (com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0351).equals(action)) copyText(item.optString("content", ""));
                    else if (com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0148).equals(action)) reportComment(item);
                    else confirmDeleteComment(item);
                }).show();
    }

    /** 复制文本到剪贴板。 */
    private void copyText(String text) {
        if (text == null || text.trim().isEmpty()) return;
        android.content.ClipboardManager clipboard =
                (android.content.ClipboardManager) requireContext()
                        .getSystemService(android.content.Context.CLIPBOARD_SERVICE);
        if (clipboard == null) return;
        clipboard.setPrimaryClip(android.content.ClipData.newPlainText("text", text));
        com.typheye.wgpro.ui.widget.WGProHint.show(requireContext(), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0446));
    }

    private void reportComment(JSONObject item) {
        String id = item.optString("id", "");
        if (id.isEmpty()) return;
        String summary = item.optString("content", "").trim();
        if (summary.isEmpty()) summary = com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1059) + id;
        if (summary.length() > 40) summary = summary.substring(0, 40) + "…";
        CommunityWeb.openReport(requireContext(), "comment", id, summary);
    }

    private void showCommentDetail(JSONObject item) {
        StringBuilder detail = new StringBuilder();
        detail.append(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1066)).append(item.optString("nick", com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0888))).append('\n');
        detail.append(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1065)).append(item.optString("created_at", com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0711))).append('\n');
        detail.append(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1060)).append(item.optString("id", com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0711))).append('\n');
        detail.append(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0231)).append(item.optString("content", ""));
        new WGProAlertDialogBuilder(requireContext()).setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1067))
                .setMessage(detail.toString())
                .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1266), null).show();
    }

    private void confirmDeleteComment(JSONObject item) {
        new WGProAlertDialogBuilder(requireContext())
                .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0574))
                .setMessage(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0571))
                .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0312), null)
                .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0568), (dialog, which) -> {
                    if (dialog instanceof WGProBottomSheetDialog) {
                        ((WGProBottomSheetDialog) dialog).dismissForReplacement();
                    }
                    new Handler(Looper.getMainLooper()).postDelayed(
                            () -> deleteComment(item), 40L);
                }).show();
    }

    private void deleteComment(JSONObject item) {
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("comment_id", item.optString("id", ""));
        WGProProgressRunner.run(this, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0569), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0809), completion ->
                account.postV2Json("dynamic_comment_delete2", fields, new tAccUtils.JsonCallback() {
                    @Override public void onSuccess(@NonNull JSONObject json) {
                        completion.success(json);
                    }

                    @Override public void onError(int code, @NonNull String message) {
                        completion.error(code, message);
                    }
                }), new WGProProgressRunner.Callback() {
            @Override public void success(@NonNull JSONObject json) {
                View root = getView();
                if (root != null) load(root);
                showResult(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0460), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1063));
            }

            @Override public void error(int code, @NonNull String message) {
                showResult(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0572), message);
            }
        });
    }

    private void showResult(String title, String message) {
        if (!isAdded()) return;
        new WGProAlertDialogBuilder(requireContext()).setTitle(title)
                .setMessage(message == null || message.trim().isEmpty() ? com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0578) : message)
                .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1266), null).show();
    }

    private void toggleLike() {
        if (dynamicId == null || !dynamicId.trim().matches("[a-fA-F0-9]{32}")) {
            showError(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0576), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0289));
            return;
        }
        Map<String, String> fields = new LinkedHashMap<>(); fields.put("dynamic_id", dynamicId);
        fields.put("action", liked ? "unlike" : "like"); likeButton.setEnabled(false);
        account.postV2Json("dynamic_reaction2", fields, new tAccUtils.JsonCallback() {
            @Override public void onSuccess(@NonNull JSONObject json) { onUi(() -> {
                liked = json.optBoolean("liked", !liked); likeCount = json.optInt("like_count", Math.max(0, likeCount + (liked ? 1 : -1)));
                likeButton.setEnabled(true); updateActions();
            }); }
            @Override public void onError(int code, @NonNull String message) { onUi(() -> { likeButton.setEnabled(true); showError(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0576), message); }); }
        });
    }

    private void toggleFavorite() {
        if (dynamicId == null || !dynamicId.trim().matches("[a-fA-F0-9]{32}")) {
            showError(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0576), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0289));
            return;
        }
        Map<String, String> fields = new LinkedHashMap<>(); fields.put("target_type", "dynamic");
        fields.put("target_key", dynamicId); fields.put("action", favorited ? "remove" : "add");
        favoriteButton.setEnabled(false); boolean before = favorited;
        account.postV2Json("collection_action2", fields, new tAccUtils.JsonCallback() {
            @Override public void onSuccess(@NonNull JSONObject json) { onUi(() -> {
                favorited = json.optBoolean("collected", !before);
                favoriteCount = Math.max(0, favoriteCount + (favorited == before ? 0 : favorited ? 1 : -1));
                favoriteButton.setEnabled(true); updateActions();
            }); }
            @Override public void onError(int code, @NonNull String message) { onUi(() -> { favoriteButton.setEnabled(true); showError(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0576), message); }); }
        });
    }

    private void updateActions() {
        // 只显示数字（图标已经表明是赞/收藏，不再加文字）
        likeButton.setText(count(likeCount));
        favoriteButton.setText(count(favoriteCount));
        tint(likeButton, liked); tint(favoriteButton, favorited);
    }

    /** 数字太大时折算成「1.2万」，保证 88dp 的按钮放得下。 */
    private static String count(int value) {
        if (value < 10000) return String.valueOf(Math.max(0, value));
        return (value / 10000) + com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0116);
    }

    private void tint(MaterialButton button, boolean active) {
        int color = com.typheye.wgpro.ui.widget.WGProColors.of(requireContext(), active ? R.color.brand_primary : R.color.text_secondary);
        button.setIconTint(ColorStateList.valueOf(color)); button.setTextColor(color);
    }

    private void finishPart(int request) {
        if (request != generation || --pending > 0) return;
        refresh.setRefreshing(false);
        if (!loadedOnce) { loadedOnce = true; ((BaseSectionActivity) requireActivity()).hideContentLoading(); }
    }

    private String relativeTime(String raw) {
        return DynamicCardFactory.relativeTime(raw);
    }

    private void showError(String title, String message) {
        new WGProAlertDialogBuilder(requireContext()).setTitle(title).setMessage(message)
                .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1266), null).show();
    }

    private void onUi(Runnable action) { if (isAdded()) requireActivity().runOnUiThread(() -> { if (isAdded()) action.run(); }); }
    private TextView text(String value, int size, boolean bold, int color) {
        TextView view = new TextView(requireContext()); view.setText(value); view.setTextSize(size);
        view.setTextColor(com.typheye.wgpro.ui.widget.WGProColors.of(requireContext(), color));
        view.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        view.setPadding(0, dp(3), 0, dp(3)); return view;
    }
    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }
    private String first(String value) {
        String clean = value == null ? "" : value.trim();
        return clean.isEmpty() ? com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0886) : clean.substring(0, 1).toUpperCase();
    }
}
