package com.kimminchul.opic

import android.app.Application
import com.kimminchul.opic.di.AppContainer
import com.kimminchul.opic.di.DefaultAppContainer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class OpicApplication : Application() {

    lateinit var container: AppContainer
        private set

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
        // 프로세스당 1회. seedVersion <= applied 가드로 재진입은 no-op이라 락이 필요 없다.
        appScope.launch { container.seedImporter.importIfNeeded() }
    }
}
