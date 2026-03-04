package com.example.myapplication.database

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map



// filename
val Context.counterDataStore: DataStore<Preferences> by preferencesDataStore(name = "counter_prefs")
class CounterDataStore(private val context: Context) {

    companion object{
        private val COUNTER_KEY = intPreferencesKey("counter")

    }
    val counterFlow : Flow<Int> = context.counterDataStore.data.map { prefs->
        prefs[COUNTER_KEY] ?: 0
    }

    suspend fun incrementCounter(){
        context.counterDataStore.edit { prefs ->
            prefs[COUNTER_KEY] = (prefs[COUNTER_KEY] ?: 0) + 1
        }
    }

    suspend fun decrementCounter(){
        context.counterDataStore.edit { prefs ->
            val current = prefs[COUNTER_KEY] ?: 0 // reading the value
            if(current > 0){
                prefs[COUNTER_KEY] = current - 1
            }
        }
    }

}