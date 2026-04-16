package com.deepseek.myapp.data

import android.content.Context
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.navigation.NavHostController
import com.deepseek.myapp.navigation.ROUTE_DASHBOARD
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.deepseek.myapp.models.Product
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.InputStream
import java.util.concurrent.TimeUnit

class ProductViewModel(var navController: NavHostController, var context: Context) {
    // IMPORTANT: Replace 'dzie9rtow' with your actual Cloudinary Cloud Name
    // and 'products' with your actual Unsigned Upload Preset.
    var cloudName = "dzie9rtow" // REPLACED WITH YOUR CLOUD NAME
    var cloudinaryUrl = "https://api.cloudinary.com/v1_1/$cloudName/image/upload"
    val uploadPreset = "products" 
    
    val databaseReference by lazy { FirebaseDatabase.getInstance().getReference("Products") }

    fun allProducts(
        product: MutableState<Product>,
        products: SnapshotStateList<Product>
    ): SnapshotStateList<Product> {
        databaseReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                products.clear()
                for (snap in snapshot.children) {
                    val value = snap.getValue(Product::class.java)
                    product.value = value!!
                    products.add(value)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, error.message, Toast.LENGTH_SHORT).show()
            }
        })
        return products
    }

    fun uploadProduct(
        imageUri: Uri?,
        name: String,
        price: String,
        description: String
    ) {
        if (name.isBlank() || price.isBlank() || description.isBlank()) {
            Toast.makeText(context, "All fields are required", Toast.LENGTH_SHORT).show()
            return
        }

        val ref = databaseReference.push()
        val currentUser = FirebaseAuth.getInstance().currentUser
        val userId = currentUser?.uid ?: ""

        // Show a processing message
        Toast.makeText(context, "Uploading...", Toast.LENGTH_SHORT).show()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val imageUrl = if (imageUri != null) {
                    uploadToCloudinary(context, imageUri)
                } else {
                    "" // Product without image
                }

                val productData = mapOf(
                    "id" to ref.key,
                    "name" to name,
                    "price" to price,
                    "description" to description,
                    "userId" to userId,
                    "imageUrl" to imageUrl
                )

                ref.setValue(productData).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(context, "Product saved successfully", Toast.LENGTH_SHORT).show()
                        navController.navigate(ROUTE_DASHBOARD)
                    } else {
                        Toast.makeText(context, "Firebase Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                    }
                }

            } catch (e: Exception) {
                Log.e("ProductUpload", "Upload failed", e)
                CoroutineScope(Dispatchers.Main).launch {
                    // This will now show the actual error message (e.g., 404 Not Found, etc.)
                    Toast.makeText(context, "Upload failed: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun uploadToCloudinary(context: Context, uri: Uri): String {
        val inputStream: InputStream? = context.contentResolver.openInputStream(uri)
        val fileBytes = inputStream?.readBytes() ?: throw Exception("Could not read image file")
        inputStream?.close()

        val requestBody = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart(
                "file",
                "image.jpg",
                RequestBody.create("image/*".toMediaTypeOrNull(), fileBytes)
            )
            .addFormDataPart("upload_preset", uploadPreset)
            .build()

        val request = Request.Builder()
            .url(cloudinaryUrl)
            .post(requestBody)
            .build()

        val client = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()

        val response = client.newCall(request).execute()
        val responseBodyString = response.body?.string()

        if (!response.isSuccessful) {
            Log.e("Cloudinary", "Error Response: $responseBodyString")
            throw Exception("Cloudinary (${response.code}): $responseBodyString")
        }

        val secureUrl = Regex("\"secure_url\":\"(.*?)\"")
            .find(responseBodyString ?: "")?.groupValues?.get(1)

        return secureUrl ?: throw Exception("Could not extract image URL from Cloudinary")
    }
}
