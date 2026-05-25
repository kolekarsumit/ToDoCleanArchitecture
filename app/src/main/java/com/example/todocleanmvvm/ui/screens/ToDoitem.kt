package com.example.todocleanmvvm.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todocleanmvvm.data.room_database.TaskItem
import com.example.todocleanmvvm.ui.theme.darkGrey
import com.example.todocleanmvvm.ui.theme.grey

@Composable
fun ToDOItem(
    item: TaskItem,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
){
    Card(
        modifier = Modifier.fillMaxSize(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            if(item.isDone) Color.LightGray.copy(alpha = 0.5f) else Color.White),
        border = BorderStroke(1.dp,grey)
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick ={onCheckedChange(!item.isDone)},
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = if (item.isDone)Icons.Filled.CheckCircle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = null,
                    tint = if(item.isDone) Color.Green else grey,
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = item.taskName,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f),
                color = if(item.isDone) grey else darkGrey,
                textDecoration = if(item.isDone) TextDecoration.LineThrough else null
            )

            Row() {
                IconButton(
                    onClick = { onEditClick()}
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Tast",
                        tint = grey,
                        modifier = Modifier.size(24.dp)
                    )
                }
                IconButton(
                    onClick = {onDeleteClick()}
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Delete  Tast",
                        tint = grey,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}