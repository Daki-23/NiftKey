package com.openboard.settings

import android.os.Bundle
import androidx.preference.PreferenceFragmentCompat
import com.openboard.R

class SettingsFragment : PreferenceFragmentCompat() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.prefs, rootKey)
    }
}
