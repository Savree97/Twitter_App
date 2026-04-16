package com.humblesolutions.twitter

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.humblesolutions.twitter.ui.theme.TwitterBorder
import com.humblesolutions.twitter.ui.theme.TwitterBlue
import com.humblesolutions.twitter.ui.theme.TwitterSecondaryText

@Composable
fun TweetCard(
    tweet: Tweet,
    isLiked: Boolean,
    onLikeClick: () -> Unit,
    onUsernameClick: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF000000))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            // Avatar — clickable to profile
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(TwitterBlue, RoundedCornerShape(50))
                    .clickable { onUsernameClick() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    tweet.username.take(1).uppercase(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                // Username — clickable to profile
                Text(
                    "@${tweet.username}",
                    color = TwitterBlue,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.clickable { onUsernameClick() }
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    tweet.content,
                    color = Color.White,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Like button
        Row(
            modifier = Modifier
                .clickable { onLikeClick() }
                .padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isLiked) "❤️" else "🤍",
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "${tweet.likeCount}",
                color = if (isLiked) Color(0xFFE0245E) else TwitterSecondaryText,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (isLiked) FontWeight.Bold else FontWeight.Normal
            )
        }
    }

    HorizontalDivider(color = TwitterBorder)
}