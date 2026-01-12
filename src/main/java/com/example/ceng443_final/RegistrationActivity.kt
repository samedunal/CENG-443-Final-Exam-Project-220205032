package com.example.ceng443_final

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.ceng443_final.data.entity.ParticipantEntity
import com.example.ceng443_final.databinding.ActivityRegistrationBinding
import com.example.ceng443_final.viewmodel.ParticipantViewModel
import java.io.File
import java.io.FileOutputStream

class RegistrationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationBinding
    private var photoPath: String = ""
    private lateinit var viewModel: ParticipantViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[ParticipantViewModel::class.java]
//  Verify button
        binding.btnVerify.setOnClickListener {

            val userIdText = binding.etUserId.text.toString()



            val intent = Intent(
                this@RegistrationActivity,
                VerificationActivity::class.java
            )
            intent.putExtra("USER_ID", userIdText)
            startActivity(intent)
        }

        // Spinner data
        val titles = arrayOf("Select Title", "Prof", "Dr", "Student")
        binding.spinnerTitle.adapter =
            android.widget.ArrayAdapter(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                titles
            )

        // Camera integration
        binding.imgPhoto.setOnClickListener {
            startActivityForResult(
                Intent(MediaStore.ACTION_IMAGE_CAPTURE),
                100
            )
        }

        // Register button
        binding.btnRegister.setOnClickListener {
            registerParticipant()
        }

        // ✅ Conference Info button (Browser Intent)
        binding.btnConferenceInfo.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://ankarabilim.edu.tr/")
            )
            startActivity(intent)
        }
    }

    private fun registerParticipant() {

        val userIdText = binding.etUserId.text.toString()
        val fullName = binding.etFullName.text.toString()
        if (binding.spinnerTitle.selectedItemPosition == 0) {
            showBigToast("Please select a title")
            return
        }


        if (userIdText.isEmpty() || fullName.isEmpty()) {
            showBigToast("Please fill all fields")
            return
        }
        if (photoPath.isEmpty()) {
            showBigToast("Please take a photo")
            return
        }

        val type = when (binding.radioGroupType.checkedRadioButtonId) {
            R.id.radioFull -> 1
            R.id.radioStudent -> 2
            R.id.radioNone -> 3
            else -> {
                showBigToast("Select a type")
                return
            }
        }

        val participant = ParticipantEntity(
            userId = userIdText.toInt(),
            fullName = fullName,
            title = binding.spinnerTitle.selectedItem.toString(),
            type = type,
            photoPath = photoPath
        )

        val liveResult = viewModel.registerParticipant(participant)
        liveResult.observe(this, object : Observer<Boolean> {
            override fun onChanged(inserted: Boolean) {
                liveResult.removeObserver(this)

                if (inserted) {
                    showBigToast("Registration OK")
                    startActivity(
                        Intent(
                            this@RegistrationActivity,
                            VerificationActivity::class.java
                        )
                    )
                    finish()
                } else {
                    showBigToast("This User ID already exists!")
                }
            }
        })
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {

            val extras = data?.extras
            val photo = extras?.get("data") as? Bitmap

            if (photo != null) {
                binding.imgPhoto.setImageBitmap(photo)

                val file = File(filesDir, "photo_${System.currentTimeMillis()}.png")
                FileOutputStream(file).use {
                    photo.compress(Bitmap.CompressFormat.PNG, 100, it)
                }
                photoPath = file.absolutePath
            } else {
                showBigToast("Camera image not available")
            }
        }

    }

    private fun showBigToast(message: String) {
        val view = LayoutInflater.from(this).inflate(R.layout.toast_custom, null)
        view.findViewById<TextView>(R.id.txtToast).text = message

        val toast = Toast(this)
        toast.view = view
        toast.duration = Toast.LENGTH_LONG
        toast.show()



    }
}
