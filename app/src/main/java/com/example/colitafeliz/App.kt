package com.example.colitafeliz

import android.app.Application
import com.example.colitafeliz.repository.DogRepository

class App : Application() {
    val dogRepo by lazy { DogRepository.get(this) }
}
