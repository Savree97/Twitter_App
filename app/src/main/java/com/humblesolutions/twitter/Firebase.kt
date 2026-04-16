package com.humblesolutions.twitter

import com.google.firebase.Firebase
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore

private val db = Firebase.firestore.collection("tweets")

fun addTweet(username: String, content: String, onDone: () -> Unit) {
    db.add(
        mapOf(
            "username" to username,
            "content" to content,
            "likeCount" to 0,
            "timestamp" to FieldValue.serverTimestamp()
        )
    ).addOnSuccessListener { onDone() }
}

fun getTweets(onResult: (List<Tweet>) -> Unit): ListenerRegistration {
    return db
        .orderBy("timestamp", Query.Direction.DESCENDING)
        .addSnapshotListener { snapshot, error ->
            if (error != null || snapshot == null) return@addSnapshotListener
            val tweets = snapshot.documents.mapNotNull { doc ->
                Tweet(
                    id = doc.id,
                    username = doc.getString("username") ?: "",
                    content = doc.getString("content") ?: "",
                    likeCount = (doc.getLong("likeCount") ?: 0).toInt()
                )
            }
            onResult(tweets)
        }
}

fun toggleLike(tweetId: String, liked: Boolean) {
    db.document(tweetId).update(
        "likeCount", FieldValue.increment(if (liked) -1L else 1L)
    )
}