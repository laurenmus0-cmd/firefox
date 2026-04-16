package com.deepseek.myapp.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.deepseek.myapp.models.User
import com.deepseek.myapp.navigation.ROUTE_DASHBOARD
import com.deepseek.myapp.navigation.ROUTE_LOGIN
import com.deepseek.myapp.navigation.ROUTE_REGISTER
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase


class AuthViewModel(var navController: NavHostController,var context: Context){
    // Use lazy initialization for FirebaseAuth to avoid crashes during Preview
    // when Firebase is not initialized.
    val mAuth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    //register function
    fun signup(fullname : String,email: String,password: String,confirmpass: String){
         //validation
         if (email.isBlank() || password.isBlank() || confirmpass.isBlank()){
             Toast.makeText(context,"Email and password cannot be  blank", Toast.LENGTH_LONG).show()
              return
         }else if (password !=confirmpass){
             Toast.makeText(context,"password do not match", Toast.LENGTH_LONG).show()
         }else{
             mAuth.createUserWithEmailAndPassword(email,password)
                 .addOnCompleteListener { task ->
                     if(task.isSuccessful) {
                         val userdata = User(fullname, email, password, mAuth.currentUser!!.uid,"user")
                         val regRef = FirebaseDatabase.getInstance().getReference()
                             .child("Users/" + mAuth.currentUser!!.uid)
                         regRef.setValue(userdata).addOnCompleteListener { regTask ->
                             if (regTask.isSuccessful) {
                                 Toast.makeText(context, "user registered succeffuly", Toast.LENGTH_LONG).show()
                                 navController.navigate(ROUTE_LOGIN)
                             } else {
                                 Toast.makeText(context, "${regTask.exception!!.message}", Toast.LENGTH_LONG).show()
                                 navController.navigate(ROUTE_REGISTER)
                             }
                         }
                     }
                     else{
                             navController.navigate(ROUTE_REGISTER)
                     }
                 }
         }
    }

     //login function
     fun login(email: String, password: String){
         mAuth.signInWithEmailAndPassword(email,password).addOnCompleteListener {
             if (it.isSuccessful){
                 Toast.makeText(context, "successfully login",Toast.LENGTH_LONG).show()
                 navController.navigate(ROUTE_DASHBOARD)
             }
             else{
                 Toast.makeText(context,"error logging in",Toast.LENGTH_SHORT).show()
             }
         }
     }
    //logout function
    fun logout(){
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN)
        {popUpTo(0)}
    }

}