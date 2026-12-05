/*
 * SPDX-FileCopyrightText: The UnknownOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.lineageparts.contributors;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;

import org.lineageos.lineageparts.R;

/** Zoomable UnknownOS logo made of the contributor names. */
public class UnknownOsContributorsFragment extends Fragment {

    private ContributorsCloudViewController mViewController;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle state) {
        ImageView image = new ImageView(inflater.getContext());
        image.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        image.setContentDescription(getString(R.string.unknownos_contributors_title));
        image.setImageResource(R.drawable.unknownos_contributors);

        mViewController = new ContributorsCloudViewController(image);
        mViewController.setMaximumScale(8f);
        mViewController.setMediumScale(3f);
        mViewController.update();
        return image;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mViewController != null) {
            mViewController.cleanup();
            mViewController = null;
        }
    }
}
