package com.cifpvg.desafio2

import android.app.Application
import com.google.firebase.FirebasePlatform
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.FirebaseOptions
import dev.gitlive.firebase.initialize

fun iniciarFirebase() {
    FirebasePlatform.initializeFirebasePlatform(
        object : FirebasePlatform() {
            private val storage = mutableMapOf<String, String>()

            override fun store(key: String, value: String) {
                storage[key] = value
            }

            override fun retrieve(key: String): String? {
                return storage[key]
            }

            override fun clear(key: String) {
                storage.remove(key)
            }

            override fun log(msg: String) {
                println(msg)
            }
        }
    )

    val options = FirebaseOptions(
        applicationId = "1:12127061683:web:7d4691e6aef68f3bf992c6",
        apiKey = "AIzaSyCY6BYrsDqnMA0mudqat2p_bPyAB8fF-oE",
        projectId = "dioses-211bf"
    )

    Firebase.initialize(Application(), options)
}
