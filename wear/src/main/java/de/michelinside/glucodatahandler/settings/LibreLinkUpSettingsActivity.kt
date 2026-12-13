package de.michelinside.glucodatahandler.settings

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import de.michelinside.glucodatahandler.R
import de.michelinside.glucodatahandler.common.preferences.SourceLibreLinkUp

/**
 * Watch-native LibreLinkUp setup.
 *
 * Uses the same preference keys and source fragment as the phone app, so the
 * existing LibreLinkUp task can authenticate and poll directly on Wear OS.
 * No credentials are copied to or requested from a paired phone.
 */
class LibreLinkUpSettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_librelinkup_settings)

        if (savedInstanceState == null) {
            val settingsFragment: Fragment = SourceLibreLinkUp()
            supportFragmentManager.beginTransaction()
                .replace(R.id.libreSettingsContainer, settingsFragment)
                .commit()
        }
    }
}
