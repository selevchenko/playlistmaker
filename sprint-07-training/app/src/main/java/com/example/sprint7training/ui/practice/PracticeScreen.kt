package com.example.sprint7training.ui.practice

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.sprint7training.R
import com.example.sprint7training.ui.theme.Sprint7TrainingTheme

@Composable
fun PracticeScreen(modifier: Modifier = Modifier) {
    var showBottomSheet by rememberSaveable { mutableStateOf(false) }

    FloatButtonExample(
        modifier = modifier.fillMaxSize(),
        callback = { showBottomSheet = true }
    )

    BottomSheetExample(
        isShowPanel = showBottomSheet,
        onDismissRequest = { showBottomSheet = false },
        content = stringResource(R.string.bottom_sheet_text)
    )
}

@Composable
fun FloatButtonExample(
    modifier: Modifier = Modifier,
    callback: () -> Unit
) {
    Box(modifier = modifier) {
        FloatingActionButton(
            modifier = Modifier
                .padding(32.dp)
                .align(Alignment.BottomEnd),
            onClick = callback,
            containerColor = Color.Gray,
            contentColor = Color.White,
            shape = CircleShape
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = stringResource(R.string.fab_add)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetExample(
    isShowPanel: Boolean,
    onDismissRequest: () -> Unit,
    content: String,
    modifier: Modifier = Modifier
) {
    val sheetState = rememberModalBottomSheetState()

    if (isShowPanel) {
        ModalBottomSheet(
            onDismissRequest = onDismissRequest,
            sheetState = sheetState
        ) {
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = content,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge
                )
                Icon(
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .size(32.dp),
                    imageVector = Icons.Default.Home,
                    contentDescription = stringResource(R.string.bottom_sheet_icon)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PracticeScreenPreview() {
    Sprint7TrainingTheme {
        PracticeScreen(modifier = Modifier.fillMaxSize())
    }
}
