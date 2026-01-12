package com.example.ceng443_final

import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.ceng443_final.databinding.ActivityVerificationBinding
import com.example.ceng443_final.viewmodel.ParticipantViewModel
import java.io.File
import android.content.Intent


class VerificationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVerificationBinding
    private lateinit var viewModel: ParticipantViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[ParticipantViewModel::class.java]

        binding.btnVerify.setOnClickListener {
            verifyUser()
        }
        binding.btnBack.setOnClickListener {
            val intent = Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
            finish()
        }



        viewModel.verifiedParticipant.observe(this) { participant ->
            if (participant == null) {
                showError("User Not Found")
                binding.rootLayout.setBackgroundColor(Color.RED)
                hideUserInfo()
            } else {
                showUserInfo(participant)
            }
        }
    }

    private fun verifyUser() {
        val idText = binding.etVerifyUserId.text.toString()

        if (idText.isEmpty()) {
            showError("Please enter User ID")
            return
        }

        viewModel.verifyParticipant(idText.toInt())
    }

    private fun showUserInfo(participant: com.example.ceng443_final.data.entity.ParticipantEntity) {
        binding.txtVerifiedName.text = "Name: ${participant.fullName}"
        binding.txtVerifiedTitle.text = "Title: ${participant.title}"

        binding.txtVerifiedName.visibility = TextView.VISIBLE
        binding.txtVerifiedTitle.visibility = TextView.VISIBLE
        binding.imgVerifiedPhoto.visibility = TextView.VISIBLE
        binding.txtVerifiedName.setTextColor(Color.BLACK)
        binding.txtVerifiedTitle.setTextColor(Color.BLACK)


        if (participant.photoPath.isNotEmpty()) {
            val file = File(participant.photoPath)
            if (file.exists()) {
                val bitmap = BitmapFactory.decodeFile(file.absolutePath)
                binding.imgVerifiedPhoto.setImageBitmap(bitmap)
            }
        }

        when (participant.type) {
            1 -> binding.rootLayout.setBackgroundColor(Color.GREEN)
            2 -> binding.rootLayout.setBackgroundColor(Color.BLUE)
            3 -> binding.rootLayout.setBackgroundColor(Color.parseColor("#FFA500")) // ORANGE
        }
    }

    private fun hideUserInfo() {
        binding.txtVerifiedName.visibility = TextView.GONE
        binding.txtVerifiedTitle.visibility = TextView.GONE
        binding.imgVerifiedPhoto.visibility = TextView.GONE
    }

    private fun showError(message: String) {
        val view = LayoutInflater.from(this).inflate(R.layout.toast_custom, null)
        view.findViewById<TextView>(R.id.txtToast).text = message

        val toast = Toast(this)
        toast.view = view
        toast.duration = Toast.LENGTH_LONG
        toast.show()
    }
}
