package com.example.myapplication.composable

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myapplication.viewmodel.ShoppingViewModel

@Composable
fun ShoppingScreen(viewModel: ShoppingViewModel= hiltViewModel()){
    //
    // name , price, quantity : OutlinedTextField
    // Button: Add Item
    // spacer
    // Lazycolumn


}