package com.owgod.personasapp

import android.app.Application
import com.owgod.personasapp.data.database.PersonaDatabase

class PersonasApplication : Application() {

    val database: PersonaDatabase by lazy {
        PersonaDatabase.getDatabase(this)
    }
}
