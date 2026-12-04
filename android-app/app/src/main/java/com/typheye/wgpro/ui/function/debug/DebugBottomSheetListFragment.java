package com.typheye.wgpro.ui.function.debug;

import android.text.InputType;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.typheye.wgpro.R;
import com.typheye.wgpro.ui.widget.WGProAlertDialogBuilder;
import com.typheye.wgpro.ui.widget.WGProBottomSheetDialog;

import java.util.ArrayList;
import java.util.List;

/**
 * 调试页「启动底部弹窗」：用 {@link WGProAlertDialogBuilder} 演示应用里各种形态的底部弹窗，
 * 均以最小配置弹出（并且都保证有办法关闭，不会把调试页卡住）。
 */
public final class DebugBottomSheetListFragment extends DebugListFragment {

    @Override protected List<Row> buildRows() {
        List<Row> rows = new ArrayList<>();
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0768), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0685), () ->
                new WGProAlertDialogBuilder(requireContext())
                        .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0494))
                        .setMessage(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1170))
                        .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0312), null)
                        .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0925), (d, w) -> toast(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0870)))
                        .show());
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0767), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0322), () ->
                new WGProAlertDialogBuilder(requireContext())
                        .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0564))
                        .setMessage(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0321))
                        .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0924), null)
                        .show());
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0766), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0926), () ->
                new WGProAlertDialogBuilder(requireContext())
                        .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0117))
                        .setMessage(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0869))
                        .setNeutralButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0962), (d, w) -> toast(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0962)))
                        .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0312), null)
                        .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0925), (d, w) -> toast(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0925)))
                        .show());
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0605), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0323), () ->
                new WGProAlertDialogBuilder(requireContext())
                        .setMessage(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0836))
                        .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0925), null)
                        .show());
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0247), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0770), () ->
                new WGProAlertDialogBuilder(requireContext())
                        .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1112))
                        .setItems(new CharSequence[]{com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1190), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1192), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1191)},
                                (d, which) -> toast(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1184) + (which + 1) + com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0044)))
                        .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0312), null)
                        .show());
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0480), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0769), () -> {
            View content = getLayoutInflater().inflate(R.layout.dialog_edittext, null, false);
            TextInputLayout inputLayout = content.findViewById(R.id.textInputLayout);
            TextInputEditText input = content.findViewById(R.id.editText);
            inputLayout.setHint(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1220));
            input.setSingleLine(true);
            input.setInputType(InputType.TYPE_CLASS_TEXT);
            new WGProAlertDialogBuilder(requireContext())
                    .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1141))
                    .setView(content)
                    .setNegativeButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0312), null)
                    .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0925), (d, w) -> toast(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1144) +
                            (input.getText() == null ? "" : input.getText().toString())))
                    .show();
        });
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1175), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0050), () -> {
            View content = View.inflate(requireContext(), R.layout.progress_dialog, null);
            TextView message = content.findViewById(android.R.id.message);
            if (message != null) message.setText(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0803));
            final WGProBottomSheetDialog dialog = new WGProAlertDialogBuilder(requireContext())
                    .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0347))
                    .setView(content)
                    .setCancelable(false)
                    .create();
            dialog.show();
            content.postDelayed(() -> {
                if (dialogsAlive()) dialog.dismiss();
            }, 1500L);
        });
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1217), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0821), () -> {
            StringBuilder text = new StringBuilder();
            for (int i = 1; i <= 40; i++) text.append(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0968)).append(i).append(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0043));
            new WGProAlertDialogBuilder(requireContext())
                    .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1216))
                    .setMessage(text.toString().trim())
                    .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1266), null)
                    .show();
        });
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0876), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0324), () ->
                new WGProAlertDialogBuilder(requireContext())
                        .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0143))
                        .setMessage(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0873))
                        .setCancelable(false)
                        .setPositiveButton(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_1266), null)
                        .show());
        add(rows, com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0986), com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0877), () ->
                new WGProAlertDialogBuilder(requireContext())
                        .setTitle(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0985))
                        .setMessage(com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0834))
                        .show());
        return rows;
    }

    private boolean dialogsAlive() {
        return isAdded() && getActivity() != null && !getActivity().isFinishing();
    }

    private void toast(String message) {
        if (isAdded()) com.typheye.wgpro.ui.widget.WGProHint.show(requireContext(), message);
    }
}
