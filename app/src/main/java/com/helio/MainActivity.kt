package com.helio

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.helio.database.AppDatabase
import com.helio.model.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.helio.helio.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = AppDatabase.getDatabase(applicationContext)
        val novoUsuario = User(name = "Rute", email = "rute@gmail.com")
        val userDao = db.userDao()

        CoroutineScope(Dispatchers.IO).launch {
            userDao.insert(novoUsuario)
            val users = userDao.getAllUsers()
            for(user in users){
                Log.d("User", "${user.id}: ${user.name} - ${user.email}")
            }
        }



    }
}