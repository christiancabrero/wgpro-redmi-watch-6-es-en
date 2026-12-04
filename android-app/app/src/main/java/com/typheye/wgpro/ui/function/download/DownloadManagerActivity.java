package com.typheye.wgpro.ui.function.download;

import androidx.fragment.app.Fragment;

import com.typheye.wgpro.ui.function.community.BaseSectionActivity;

/** 下载管理页：应用栏子标签「下载中 / 已完成」。 */
public final class DownloadManagerActivity extends BaseSectionActivity {
    @Override
    protected String screenTitle() {
        return com.typheye.wgpro.utils.I18n.s(com.typheye.wgpro.R.string.wg_s_0138);
    }

    @Override
    protected Fragment createContent() {
        return new DownloadManagerFragment();
    }
}
