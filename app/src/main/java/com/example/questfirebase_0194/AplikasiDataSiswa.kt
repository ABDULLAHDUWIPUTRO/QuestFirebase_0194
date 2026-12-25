package com.example.questfirebase_0194

import android.app.Application
import com.example.questfirebase_0194.repositori.FirebaseRepositorySiswa
import com.example.questfirebase_0194.repositori.RepositorySiswa

class ContainerApp {
    val repositorySiswa: RepositorySiswa by lazy {
        FirebaseRepositorySiswa()
    }
}

class AplikasiDataSiswa : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerApp()
    }
}
