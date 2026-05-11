package com.cityflocks.service

import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.cloud.FirestoreClient
import com.google.cloud.firestore.Firestore

object FirestoreService {
    val db: Firestore by lazy {
        // Check for Emulator Environment Variable
        val emulatorHost = System.getenv("FIRESTORE_EMULATOR_HOST")
        
        val options = FirebaseOptions.builder()
            .setCredentials(GoogleCredentials.getApplicationDefault())
            .setProjectId("city-flocks-graphql")
            .build()

        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseApp.initializeApp(options)
        }
        
        val firestore = FirestoreClient.getFirestore()
        
        if (!emulatorHost.isNullOrEmpty()) {
            println("Connecting to Firestore Emulator at $emulatorHost")
        }
        
        firestore
    }
}
