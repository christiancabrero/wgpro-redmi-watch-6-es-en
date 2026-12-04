package com.typheye.wgpro.ui.function.debug;

import android.content.Intent;
import android.widget.Toast;

import com.typheye.wgpro.ui.SplashActivity;
import com.typheye.wgpro.ui.function.PreviewActivity;
import com.typheye.wgpro.ui.function.ScanQRActivity;
import com.typheye.wgpro.ui.function.WebActivity;
import com.typheye.wgpro.ui.function.account.AccMangerActivity;
import com.typheye.wgpro.ui.function.account.UserDetailActivity;
import com.typheye.wgpro.ui.function.community.AccountListActivity;
import com.typheye.wgpro.ui.function.community.AppDetailActivity;
import com.typheye.wgpro.ui.function.community.ChatActivity;
import com.typheye.wgpro.ui.function.community.CloudListFragment;
import com.typheye.wgpro.ui.function.community.ContactActivity;
import com.typheye.wgpro.ui.function.community.DynamicDetailActivity;
import com.typheye.wgpro.ui.function.community.NotificationActivity;
import com.typheye.wgpro.ui.function.community.ResourceDetailActivity;
import com.typheye.wgpro.ui.function.device.AddDeviceActivity;
import com.typheye.wgpro.ui.function.settings.SettingsActivity;
import com.typheye.wgpro.ui.main.MainActivity;
import com.typheye.wgpro.ui.oobe.OobeActivity;
import com.typheye.wgpro.ui.widget.WGProAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * 调试页「启动 Activity」：列出应用里存在的所有 Activity，逐个以「最小传参」启动，
 * 保证每个页面都能顺利加载（内容页给空/占位参数，走各自的空态或错误态）。
 *
 * <p>有意排除：
 * <ul>
 *     <li>{@code com.journeyapps.barcodescanner.CaptureActivity}（第三方扫码内部页，正常入口是 ScanQRActivity）。</li>
 * </ul>
 */
public final class DebugActivityListFragment extends DebugListFragment {

    @Override protected List<Row> buildRows() {
        List<Row> rows = new ArrayList<>();
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0064), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0493), new Intent(requireContext(), MainActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0072), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0334), new Intent(requireContext(), SplashActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0071), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1048), new Intent(requireContext(), SettingsActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0051), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0997), new Intent(requireContext(), AccMangerActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0073), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0737), new Intent(requireContext(), TestActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0060), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0426), new Intent(requireContext(), CrashActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0070), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1228), new Intent(requireContext(), ScanQRActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0053), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0545), new Intent(requireContext(), AddDeviceActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0065), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1193), new Intent(requireContext(), NotificationActivity.class));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0058), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0974), new Intent(requireContext(), ContactActivity.class)
                .putExtra(ContactActivity.EXTRA_MODE, CloudListFragment.MODE_FOLLOWERS)
                .putExtra(ContactActivity.EXTRA_EXPECTED_COUNT, -1));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0057), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0452), new Intent(requireContext(), ContactActivity.class)
                .putExtra(ContactActivity.EXTRA_MODE, CloudListFragment.MODE_BLOCKED)
                .putExtra(ContactActivity.EXTRA_EXPECTED_COUNT, -1));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0056), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0104), new Intent(requireContext(), ChatActivity.class)
                .putExtra(ChatActivity.EXTRA_PEER_UID, "10000")
                .putExtra(ChatActivity.EXTRA_PEER_NAME, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0074)));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0077), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0105), new Intent(requireContext(), UserDetailActivity.class)
                .putExtra(UserDetailActivity.EXTRA_TARGET_UID, "10000"));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0052), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0529), new Intent(requireContext(), AccountListActivity.class)
                .putExtra(AccountListActivity.EXTRA_MODE, CloudListFragment.MODE_COLLECTION_DYNAMIC)
                .putExtra(AccountListActivity.EXTRA_TITLE, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0528)));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0061), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0965), new Intent(requireContext(), DynamicDetailActivity.class)
                .putExtra(DynamicDetailActivity.EXTRA_DYNAMIC_ID, ""));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0055), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0964), new Intent(requireContext(), AppDetailActivity.class)
                .putExtra(AppDetailActivity.EXTRA_APP_JSON, "{}"));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0069), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0964), new Intent(requireContext(), ResourceDetailActivity.class)
                .putExtra(ResourceDetailActivity.EXTRA_RESOURCE_JSON, "{}"));
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0080), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0539), new Intent(requireContext(), WebActivity.class)
                .putExtra("URL", "https://service.typheye.cn/site/user/center/"));
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0067), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1231), () -> {
            try {
                PreviewActivity.open(requireContext(), "https://typheye.cn/favicon.ico");
            } catch (Exception e) {
                toast(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0332) + e);
            }
        });
        launch(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0066), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0595), new Intent(requireContext(), OobeActivity.class));

        return rows;
    }

    private void launch(List<Row> rows, CharSequence title, CharSequence subtitle, Intent intent) {
        add(rows, title, subtitle, () -> start(intent));
    }

    private void start(Intent intent) {
        try {
            requireContext().startActivity(intent);
        } catch (Exception e) {
            toast(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0332) + e);
        }
    }

    private void toast(String message) {
        if (isAdded()) com.typheye.wgpro.ui.widget.WGProHint.show(requireContext(), message);
    }
}
