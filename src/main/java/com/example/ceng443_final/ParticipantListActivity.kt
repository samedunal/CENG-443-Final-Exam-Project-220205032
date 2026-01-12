package com.example.ceng443_final

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ceng443_final.databinding.ActivityParticipantListBinding
import com.example.ceng443_final.viewmodel.ParticipantViewModel

class ParticipantListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityParticipantListBinding
    private lateinit var viewModel: ParticipantViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityParticipantListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(this)[ParticipantViewModel::class.java]

        viewModel.participants.observe(this) { participants ->
            binding.recyclerView.adapter = ParticipantAdapter(participants)
        }

        viewModel.loadAllParticipants()
    }
}
