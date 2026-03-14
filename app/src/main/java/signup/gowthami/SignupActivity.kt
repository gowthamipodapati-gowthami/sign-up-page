package signup.gowthami

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class SignupActivity : AppCompatActivity() {

    lateinit var auth: FirebaseAuth
    lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        val name = findViewById<EditText>(R.id.nameSignup)
        val email = findViewById<EditText>(R.id.emailSignup)
        val password = findViewById<EditText>(R.id.passwordSignup)
        val signupBtn = findViewById<Button>(R.id.signupBtn)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        signupBtn.setOnClickListener {

            val userName = name.text.toString()
            val userEmail = email.text.toString()
            val userPassword = password.text.toString()

            auth.createUserWithEmailAndPassword(userEmail,userPassword)
                .addOnCompleteListener {

                    if(it.isSuccessful){

                        val uid = auth.currentUser!!.uid

                        database.reference.child("Users").child(uid)
                            .child("name").setValue(userName)

                        startActivity(Intent(this, HomeActivity::class.java))
                    }
                }
        }
    }
}