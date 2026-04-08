package co.gul.opener.core.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.gul.opener.ui.theme.NeonPulse

@Composable
fun DiscoveryButton(
    active: Boolean,
    loading: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val buttonColor = if (active) NeonPulse else MaterialTheme.colorScheme.primary

    val contentColor = if (active) Color(0xFF001F24) else MaterialTheme.colorScheme.onPrimary

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        PulsingRadar(active = active && !loading, modifier = Modifier.size(120.dp))
        Button(
            onClick = onClick,
            enabled = !loading,
            colors = ButtonDefaults.buttonColors(
                containerColor = buttonColor,
                contentColor = contentColor
            ),
            shape = CircleShape,
            modifier = Modifier.size(88.dp),
            contentPadding = PaddingValues(0.dp)
        ) {
            if (loading)
                CircularProgressIndicator(
                    color = contentColor,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(28.dp)
                )
            else
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (active) "HIDE" else "GO",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = contentColor
                    )
                    if (!active)
                        Text(
                            text = "VISIBLE",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = contentColor
                        )
                }
        }
    }
}