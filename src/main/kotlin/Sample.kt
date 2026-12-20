package dev.jen.sample68
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable

fun toggle(selected: Set<Int>, id: Int) = if (id in selected) selected - id else selected + id

@Composable fun Favorites() {
    var selected by rememberSaveable { mutableStateOf(intArrayOf()) }
    Column {
        listOf("Tea","Coffee","Cocoa").forEachIndexed { id, label ->
            Button(onClick = { selected = toggle(selected.toSet(),id).toIntArray() }) {
                Text(if (id in selected) "Remove $label" else "Save $label")
            }
        }
    }
}
