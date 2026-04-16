package com.humblesolutions.twitter

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.humblesolutions.twitter.ui.theme.TwitterBlack
import com.humblesolutions.twitter.ui.theme.TwitterBlue
import com.humblesolutions.twitter.ui.theme.TwitterBorder
import com.humblesolutions.twitter.ui.theme.TwitterSecondaryText


@Composable
fun MainScreen() {

    var username by remember { mutableStateOf("") }
    var isLoggedIn by remember { mutableStateOf(false) }
    var tweets by remember { mutableStateOf(listOf<Tweet>()) }
    var newTweet by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var likedTweetIds by remember { mutableStateOf(setOf<String>()) }
    var searchQuery by remember { mutableStateOf("") }
    var isSearching by remember { mutableStateOf(false) }
    var selectedProfileUser by remember { mutableStateOf<String?>(null) }

    fun loadTweets() {
        getTweets { data: List<Tweet> ->
            tweets = data
            isLoading = false
        }
    }

    val filteredTweets = if (searchQuery.isBlank()) tweets
    else tweets.filter {
        it.content.contains(searchQuery, ignoreCase = true) ||
                it.username.contains(searchQuery, ignoreCase = true)
    }

    if (!isLoggedIn) {
        // ── LOGIN SCREEN ──────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF000000),
                            Color(0xFF1A0533),
                            Color(0xFF000000)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(TwitterBlue, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("𝕏", color = Color.White,
                        style = MaterialTheme.typography.headlineLarge)
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text("Welcome back", color = Color.White,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(8.dp))

                Text("Sign in to see what's happening",
                    color = TwitterSecondaryText,
                    style = MaterialTheme.typography.bodyMedium)

                Spacer(modifier = Modifier.height(40.dp))

                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Username") },
                    leadingIcon = {
                        Text("@", color = TwitterSecondaryText,
                            style = MaterialTheme.typography.bodyLarge)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = TwitterBlue,
                        unfocusedBorderColor = Color(0xFF2F3336),
                        focusedLabelColor = TwitterBlue,
                        unfocusedLabelColor = TwitterSecondaryText,
                        focusedContainerColor = Color(0xFF16181C),
                        unfocusedContainerColor = Color(0xFF16181C)
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = { isLoggedIn = true; loadTweets() },
                    enabled = username.isNotBlank(),
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TwitterBlue,
                        disabledContainerColor = Color(0xFF2D1B4A)
                    )
                ) {
                    Text("Get Started",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold)
                }
            }
        }

    } else if (selectedProfileUser != null) {
        // ── PROFILE SCREEN ────────────────────────────────────────
        val profileTweets = tweets.filter { it.username == selectedProfileUser }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(TwitterBlack)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "←",
                    color = Color.White,
                    fontSize = 20.sp,
                    modifier = Modifier
                        .clickable { selectedProfileUser = null }
                        .padding(end = 16.dp)
                )
                Text(
                    "@$selectedProfileUser",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            HorizontalDivider(color = TwitterBorder)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF16181C))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(TwitterBlue, RoundedCornerShape(50)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        selectedProfileUser!!.take(1).uppercase(),
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    "@$selectedProfileUser",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "${profileTweets.size} tweets",
                    color = TwitterSecondaryText,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            HorizontalDivider(color = TwitterBorder)

            LazyColumn {
                items(profileTweets) { tweet ->
                    TweetCard(
                        tweet = tweet,
                        isLiked = tweet.id in likedTweetIds,
                        onLikeClick = {
                            toggleLike(tweet.id, tweet.id in likedTweetIds)
                            likedTweetIds = if (tweet.id in likedTweetIds)
                                likedTweetIds - tweet.id
                            else
                                likedTweetIds + tweet.id
                        }
                    )
                }
            }
        }

    } else {
        // ── FEED SCREEN ───────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(TwitterBlack)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    if (isSearching) "Search" else "Home",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        if (isSearching) "✕" else "🔍",
                        color = Color.White,
                        fontSize = 18.sp,
                        modifier = Modifier.clickable {
                            isSearching = !isSearching
                            if (!isSearching) searchQuery = ""
                        }
                    )
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(TwitterBlue, RoundedCornerShape(50))
                            .clickable { selectedProfileUser = username },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            username.take(1).uppercase(),
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (isSearching) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text("Search tweets or users...",
                            color = TwitterSecondaryText)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(50),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = TwitterBlue,
                        unfocusedBorderColor = Color(0xFF2F3336),
                        focusedContainerColor = Color(0xFF16181C),
                        unfocusedContainerColor = Color(0xFF16181C)
                    )
                )
            }

            HorizontalDivider(color = TwitterBorder)

            if (!isSearching) {
                Column(
                    modifier = Modifier
                        .background(Color(0xFF16181C))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(TwitterBlue, RoundedCornerShape(50)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                username.take(1).uppercase(),
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        OutlinedTextField(
                            value = newTweet,
                            onValueChange = { if (it.length <= 280) newTweet = it },
                            placeholder = {
                                Text("What's happening?", color = TwitterSecondaryText)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = TwitterBlue,
                                unfocusedBorderColor = Color(0xFF2F3336),
                                focusedContainerColor = Color(0xFF1E2124),
                                unfocusedContainerColor = Color(0xFF1E2124)
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${newTweet.length}/280",
                            color = when {
                                newTweet.length > 260 -> Color(0xFFE0245E)
                                newTweet.length > 200 -> Color(0xFFFFA500)
                                else -> TwitterSecondaryText
                            },
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = if (newTweet.length > 260)
                                FontWeight.Bold else FontWeight.Normal
                        )

                        Button(
                            onClick = {
                                addTweet(
                                    username = username,
                                    content = newTweet,
                                    onDone = { newTweet = "" }
                                )
                                // loadTweets() removed — snapshot listener
                                // handles real time updates automatically
                            },
                            enabled = newTweet.isNotBlank(),
                            modifier = Modifier.height(38.dp),
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TwitterBlue,
                                disabledContainerColor = Color(0xFF2D1B4A)
                            )
                        ) {
                            Text("Tweet", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                HorizontalDivider(color = TwitterBorder)
            }

            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = TwitterBlue)
                }
            } else {
                if (filteredTweets.isEmpty() && searchQuery.isNotBlank()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "No results for \"$searchQuery\"",
                            color = TwitterSecondaryText,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                } else {
                    LazyColumn {
                        items(filteredTweets) { tweet ->
                            TweetCard(
                                tweet = tweet,
                                isLiked = tweet.id in likedTweetIds,
                                onLikeClick = {
                                    toggleLike(tweet.id, tweet.id in likedTweetIds)
                                    likedTweetIds = if (tweet.id in likedTweetIds)
                                        likedTweetIds - tweet.id
                                    else
                                        likedTweetIds + tweet.id
                                },
                                onUsernameClick = { selectedProfileUser = tweet.username }
                            )
                        }
                    }
                }
            }
        }
    }
}