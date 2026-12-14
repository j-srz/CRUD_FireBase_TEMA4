package com.example.crud_firebase

import android.app.Application
import com.google.firebase.database.FirebaseDatabase

class CrudFireBaseApp : Application() {
    override fun onCreate() {
        super.onCreate()
        runCatching {
            FirebaseDatabase.getInstance().setPersistenceEnabled(true)
        }
    }
}
