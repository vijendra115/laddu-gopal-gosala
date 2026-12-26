package com.laddugopal.gosala.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore("gosala_session")

@Singleton
class SessionStore @Inject constructor(@ApplicationContext private val context:Context) {
 private val roleKey=stringPreferencesKey("role")
 private val phoneKey=stringPreferencesKey("phone")
 val role=context.dataStore.data.map { it[roleKey] ?: "" }
 val phone=context.dataStore.data.map { it[phoneKey] ?: "" }
 suspend fun login(role:String,phone:String){ context.dataStore.edit { it[roleKey]=role; it[phoneKey]=phone } }
 suspend fun logout(){ context.dataStore.edit { it.remove(roleKey); it.remove(phoneKey) } }
}
