package com.example.ryyn

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    //Deklarasi Variabel
    private lateinit var user: EditText
    private lateinit var pass: EditText
    private lateinit var bLogin: Button
    private lateinit var isiUser:String
    private lateinit var isiPass:String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //memanggil widget
        user=findViewById(R.id.txtusername)
        pass=findViewById(R.id.txtpass)
        bLogin=findViewById(R.id.btnlogin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Ketika Tombol di Klik
        bLogin.setOnClickListener(){
            isiUser=user.text.toString()
            isiPass=pass.text.toString()


            if (isiUser=="suzuhime" && isiPass=="suzuki"){
                Toast.makeText(applicationContext,"Login Berhasil", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@MainActivity,home::class.java))
                finish()
            }
            else{
                AlertDialog.Builder(this).apply {
                    setCancelable(false)
                    setMessage("Username atau Password Salah !")
                    setPositiveButton("Keluar"){
                            _,_ ->
                        finishAndRemoveTask()
                        Toast.makeText(applicationContext,"Ulah Kapok", Toast.LENGTH_SHORT).show()
                    }
                    setNegativeButton("Ulangi"){
                            dialog,_ ->
                        dialog.cancel()
                    }
                    create()
                    show()
                }
            }
        }
    }
}