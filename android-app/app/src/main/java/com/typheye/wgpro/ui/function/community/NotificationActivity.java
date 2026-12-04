package com.typheye.wgpro.ui.function.community;

import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;

import com.typheye.wgpro.R;
import com.typheye.wgpro.ui.widget.WGProAlertDialogBuilder;
import com.typheye.wgpro.utils.InboxNotificationHelper;

public class NotificationActivity extends BaseSectionActivity {
    @Override protected String screenTitle() { return com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1420); }
    @Override protected Fragment createContent() {
        return CloudListFragment.newInstance(CloudListFragment.MODE_NOTIFICATIONS);
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_notification, menu);
        MenuItem more = menu.findItem(R.id.action_notification_more);
        if (more != null && more.getIcon() != null) {
            Drawable icon = DrawableCompat.wrap(more.getIcon()).mutate();
            DrawableCompat.setTint(icon, com.typheye.wgpro.ui.widget.WGProColors.of(this, R.color.text_primary));
            more.setIcon(icon);
        }
        return true;
    }

    @Override public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_notification_more) {
            showInboxMenu();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showInboxMenu() {
        boolean dnd = InboxNotificationHelper.isDoNotDisturb(this);
        String dndLabel = dnd ? com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0222) : com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0498);
        new WGProAlertDialogBuilder(this).setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1331))
                .setItems(new CharSequence[]{com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0864), dndLabel}, (dialog, which) -> {
                    if (which == 0) confirmClearMessages();
                    else confirmToggleDoNotDisturb(!dnd);
                }).show();
    }

    private void confirmClearMessages() {
        new WGProAlertDialogBuilder(this)
                .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0864))
                .setMessage(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0413))
                .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0312), null)
                .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0860), (dialog, which) -> {
                    Fragment current = getSupportFragmentManager()
                            .findFragmentById(R.id.section_container);
                    if (current instanceof CloudListFragment) {
                        ((CloudListFragment) current).clearMessageList();
                    }
                    showResult(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0465), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0944));
                }).show();
    }

    private void confirmToggleDoNotDisturb(boolean enabled) {
        new WGProAlertDialogBuilder(this)
                .setTitle(enabled ? com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0498) : com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0222))
                .setMessage(enabled
                        ? com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0500)
                        : com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0223))
                .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0312), null)
                .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1368), (dialog, which) -> {
                    InboxNotificationHelper.setDoNotDisturb(this, enabled);
                    // 让首页红点立即跟随免打扰状态
                    com.typheye.wgpro.core.PushService.notifyDoNotDisturbChanged(this);
                    showResult(enabled ? com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0204) : com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0203),
                            enabled ? com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0599) : com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0598));
                }).show();
    }

    private void showResult(String title, String message) {
        new WGProAlertDialogBuilder(this).setTitle(title).setMessage(message)
                .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1266), null).show();
    }
}
