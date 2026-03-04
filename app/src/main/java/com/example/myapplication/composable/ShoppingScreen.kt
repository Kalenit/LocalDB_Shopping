package com.example.myapplication.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.room.Delete
import com.example.myapplication.entites.ShoppingItem
import com.example.myapplication.viewmodel.ShoppingViewModel

@Composable
fun ShoppingScreen(viewModel: ShoppingViewModel= hiltViewModel()) {
    //
    // name , price, quantity : OutlinedTextField
    // Button: Add Item
    // spacer
    // Lazycolumn

    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    // val items by viewModel.items.collectAsState() // Composable lifecycle

    val items by viewModel.items.collectAsStateWithLifecycle() // automatically pauses when app goes in backgrd//Android lifecyele


    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter name") })

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Enter price") })

        OutlinedTextField(
            value = quantity,
            onValueChange = { quantity = it },
            label = { Text("Enter quantity") })


        Button(onClick = {
            viewModel.addItem(name, price, quantity)
            name = ""; price = ""; quantity = ""
        }) {
            Text("Add Item")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn() {
            items(items) { item ->
                // itemname ; checkbox ; delete button
                // price
                ShoppingItemRow(
                    item,
                    onToggle = { viewModel.toggleBought(item) },
                    onDelete = { viewModel.deleteItem(item) })
            }
        }

    }
}

    @Composable
    fun ShoppingItemRow(item: ShoppingItem, onToggle:() -> Unit, onDelete: () ->Unit){
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        ) {

            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically

            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(item.name)
                    Text("$${item.price} x ${item.quantity}")
                }
                Checkbox(
                    checked = item.isBought,
                    onCheckedChange = { onToggle() }
                )
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete")
                }


            }
        }
    }




