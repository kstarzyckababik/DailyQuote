package com.itsolutions.quoteapp.ui.screen
import android.content.Intent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itsolutions.quoteapp.domain.model.Quote
import com.itsolutions.quoteapp.ui.theme.PurpleGrey40

@Composable
fun QuoteScreen(
    quote: Quote?,
    isFavorite: Boolean,
    onNewQuote: () -> Unit,
    onToggleFavorite: () -> Unit
) {

    Surface(modifier = Modifier.fillMaxSize()) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {




            quote?.let {

                Card(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(24.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = it.text,
                            style = MaterialTheme.typography.headlineSmall,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "- ${it.author}",
                            fontStyle = FontStyle.Italic
                        )

                        IconButton(
                            onClick = onToggleFavorite,

                        ) {
                            Icon(
                                imageVector =
                                    if (isFavorite)
                                        Icons.Default.Favorite
                                    else
                                        Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite"
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                quote?.let {
                    ShareButton(it)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onNewQuote,
                    colors = ButtonDefaults.buttonColors(
                        PurpleGrey40.copy(alpha = 0.5f)
                    )
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "New quote")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("New Quote")
                }
            }
        }
    }
}


@Composable
fun ShareButton(quote: Quote) {
    val context = LocalContext.current

    Button(
        colors = ButtonDefaults.buttonColors(PurpleGrey40),
        onClick = {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(
                Intent.EXTRA_TEXT,
                "\"${quote.text}\" - ${quote.author}"
            )
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, null)
        context.startActivity(shareIntent)
    }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Share,
                contentDescription = "Share"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Share")
        }
    }
}

@Composable
fun AnimatedQuote(quote: Quote?) {

    val alpha: Float by animateFloatAsState(
        targetValue = if (quote != null) 1f else 0f,
        animationSpec = tween(durationMillis = 500)
    )

    quote?.let {
        Text(
            text = it.text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(16.dp)
                .alpha(alpha)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "- ${it.author}",
            fontStyle = FontStyle.Italic,
            modifier = Modifier.alpha(alpha)
        )
    }
}