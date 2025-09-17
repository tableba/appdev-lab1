package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab1.data.Datasource
import com.example.lab1.model.Sentence
import com.example.lab1.ui.theme.Lab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RandomSentenceApp()
                }
            }
        }
    }
}
@Composable
fun RandomSentenceApp () {
    RandomSentenceCard(stringRes = RandomSentence().stringResourceId)
}

@Preview
@Composable
fun RandomSentenceCardPreview() {
    RandomSentenceCard(stringRes = RandomSentence().stringResourceId)

}

@Composable
fun RandomSentenceCard (modifier: Modifier = Modifier, stringRes: Int) {
    var sentenceRes: Int by remember {mutableStateOf(RandomSentence().stringResourceId)}

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column (
            modifier = Modifier .padding(16.dp, bottom = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painterResource(R.drawable.construction_worker),
                contentDescription = "Image of a constuction worker.",
                modifier = Modifier.fillMaxWidth()
            )
            Text (
                text = stringResource(sentenceRes),
                modifier = Modifier.fillMaxWidth(0.9f).padding(top = 30.dp),
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )
            Button(
                onClick = {
                    sentenceRes = RandomSentence().stringResourceId
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),
                border = BorderStroke(2.dp, Color.White),
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.padding(16.dp)            ) {
                Text ("Click me")
            }
        }
    }

}

private fun RandomSentence(): Sentence {
    val sentenceList: List<Sentence> = Datasource().loadSentences()
    return sentenceList.random()
}