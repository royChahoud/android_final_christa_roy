package com.example.hugyourmug.data.repository

import com.example.hugyourmug.model.Category
import com.google.firebase.firestore.FirebaseFirestore

class MenuRepository {

    private val db = FirebaseFirestore.getInstance()

    fun getCategories(onResult: (List<Category>, String?) -> Unit) {
        db.collection("categories")
            .orderBy("orderIndex")
            .get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.documents.map { doc ->
                    Category(
                        id = doc.id,
                        name = doc.getString("name") ?: "",
                        orderIndex = doc.getLong("orderIndex") ?: 0,
                        imageUrl = doc.getString("imageUrl") ?: ""
                    )
                }
                onResult(list, null)
            }
            .addOnFailureListener { e ->
                onResult(emptyList(), e.message)
            }
    }
}
