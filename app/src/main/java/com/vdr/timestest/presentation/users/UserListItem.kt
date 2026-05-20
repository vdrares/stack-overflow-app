package com.vdr.timestest.presentation.users

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.vdr.timestest.domain.model.User

@Composable
fun UserListItem(
    modifier: Modifier = Modifier,
    user: User,
    onFollowToggle: () -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            if (user.profileImageUrl != null) {
                AsyncImage(
                    modifier = Modifier.fillMaxSize(),
                    contentDescription = null,
                    model = user.profileImageUrl,
                    contentScale = ContentScale.Crop
                )
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = user.displayName,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Reputation: ${formatReputation(user.reputation)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (user.isFollowing) {
            OutlinedButton(onClick = onFollowToggle) {
                Text("Unfollow")
            }
        } else {
            Button(onClick = onFollowToggle) {
                Text("Follow")
            }
        }
    }
}

private fun formatReputation(reputation: Long): String = when {
    reputation >= 1_000_000 -> "%.1fM".format(reputation / 1_000_000.0)
    reputation >= 1_000 -> "%.1fk".format(reputation / 1_000.0)
    else -> reputation.toString()
}