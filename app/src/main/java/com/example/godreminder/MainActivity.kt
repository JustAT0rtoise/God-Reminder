package com.example.godreminder

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat
import com.example.godreminder.ui.theme.GodReminderTheme

private const val CHANNEL_PRAYER_ID: String = "prayer_channel"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GodReminderTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        createNotificationChannel(this)
    }
}

fun createNotificationChannel(context: Context) {
    // Create the NotificationChannel, but only on API 26+ because
    // the NotificationChannel class is not in the Support Library.
    if(Build.VERSION.SDK_INT < Build.VERSION_CODES.O){
        println("Preventing creation of notification channel as the current Android vers is < API 26.")
        return
    }

    // TODO: Figure out why R.string.[whatever] is not showing up as valid
    val name = context.getString(R.string.channel_prayer_name)
    val descriptionText = context.getString(R.string.channel_prayer_description)
    val importance = NotificationManager.IMPORTANCE_DEFAULT
    val channel = NotificationChannel(CHANNEL_PRAYER_ID, name, importance).apply {
        description = descriptionText
    }
    // Register the channel with the system.
    // NotificationManager::class.java is more modern than Context.NOTIFICATION_SERVICE, so keep using the latter.
    val notificationManager: NotificationManager =
        context.getSystemService(NotificationManager::class.java) as NotificationManager
    notificationManager.createNotificationChannel(channel)
}

fun sendTestNotification(context: Context){
    println("SENDING TEST NOTIF")
    var builder = NotificationCompat.Builder(context, CHANNEL_PRAYER_ID)
}



// Context is nullable so that GreetingPreview can compose
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier, context: Context? = null) {
    Column(

    ) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
        Button(
            onClick = {
                if(context != null)
                sendTestNotification(context)
            }
        ) { }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GodReminderTheme {
        Greeting("Android")
    }
}

// TODO: Example functions to implement in the program in the future

@Composable
// Modified from https://developer.android.com/develop/ui/compose/notifications/channels#UpdateChannel
fun temp_userOpenNotificationChannelSettings(context: Context){
    val intent = Intent(Settings.ACTION_CHANNEL_NOTIFICATION_SETTINGS).apply {
        putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        putExtra(Settings.EXTRA_CHANNEL_ID, CHANNEL_PRAYER_ID)
    }
    Button(onClick = {
        context.startActivity(intent)
    }) {
        Text("Open Channel Settings")
    }
}