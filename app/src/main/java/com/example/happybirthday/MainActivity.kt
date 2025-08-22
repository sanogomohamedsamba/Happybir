package com.example.happybirthday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.HappyBirthdayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HappyBirthdayTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MessageWithImage(
                        text = stringResource(R.string.congratulations_message),
                        author = stringResource(R.string.sender_name)
                    )
                }
            }
        }
    }
}

@Composable
fun MessageText(text: String, author: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        Text(
            text = text,
            fontSize = 80.sp,
            lineHeight = 100.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = author,
            fontSize = 28.sp,
            modifier = Modifier
                .padding(12.dp)
                .align(alignment = Alignment.End)
        )
    }
}

@Composable
fun MessageWithImage(text: String, author: String, modifier: Modifier = Modifier) {
    val backgroundImage = painterResource(R.drawable.androidparty)
    Box(modifier) {
        Image(
            painter = backgroundImage,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.6F
        )
        MessageText(
            text = text,
            author = author,
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CardPreview() {
    HappyBirthdayTheme {
        MessageWithImage(
            text = stringResource(R.string.congratulations_message),
            author = stringResource(R.string.sender_name)
        )
    }
}
