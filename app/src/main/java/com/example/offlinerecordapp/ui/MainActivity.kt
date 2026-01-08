package com.example.offlinerecords.ui

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.offlinerecords.databinding.ActivityMainBinding
import com.example.offlinerecords.utils.NetworkMonitor
import com.google.firebase.Firebase
import com.google.firebase.crashlytics.crashlytics

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: RecordViewModel by viewModels()
    private lateinit var adapter: RecordAdapter
    private lateinit var networkMonitor: NetworkMonitor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = RecordAdapter(emptyList())
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter


        networkMonitor = NetworkMonitor(this) {
            viewModel.syncWhenInternetBack()
        }

        networkMonitor.register()


        viewModel.records.observe(this) { records ->
            adapter.updateData(records)
        }
//        viewModel.records.observe(this) {
//            Log.d("UI", "Records updated: ${it.map { r -> r.isSynced }}")
//        }

        // SAVE BUTTON
        binding.addButton.setOnClickListener {
            val title = binding.titleEditText.text.toString()
            val body = binding.bodyEditText.text.toString()

            if (title.isNotEmpty() && body.isNotEmpty()) {
                viewModel.addRecord(title, body)

                binding.titleEditText.text?.clear()
                binding.bodyEditText.text?.clear()
            }

//            throw RuntimeException("Test Crash for Firebase Crashlytics")
        }

        val crashlytics = Firebase.crashlytics
        crashlytics.setCustomKey("user_tier", "premium")
        crashlytics.log("App started and local Room DB initialized")

    }

    override fun onResume() {
        super.onResume()
        viewModel.syncWhenInternetBack()
    }

    override fun onDestroy() {
        super.onDestroy()
        networkMonitor.unregister()
    }
}
