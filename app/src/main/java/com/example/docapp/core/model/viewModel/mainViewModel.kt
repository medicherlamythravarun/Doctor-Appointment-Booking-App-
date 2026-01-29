package com.example.docapp.core.model.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.docapp.core.model.CategoryModel // Make sure this is imported
import com.example.docapp.core.model.doctor
import com.google.firebase.database.*

class mainViewModel: ViewModel() {
    private val db = FirebaseDatabase.getInstance()

    // Category LiveData
    private val _category = MutableLiveData<List<CategoryModel>>(emptyList())
    val category: LiveData<List<CategoryModel>> = _category
    private var categoryLoaded = false

    // DOCTOR LiveData (This fixes the "doctors" error)
    private val _doctors = MutableLiveData<List<doctor>>(emptyList())
    val doctors: LiveData<List<doctor>> = _doctors
    private var doctorsLoaded = false

    fun loadCategory(force: Boolean = false){
        if(categoryLoaded && !force) return
        categoryLoaded = true
        val ref = db.getReference("Category")

        ref.addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot){
                val items = mutableListOf<CategoryModel>()
                for(child in snapshot.children){
                    child.getValue(CategoryModel::class.java)?.let{ items.add(it) }
                }
                _category.value = items
            }
            override fun onCancelled(error: DatabaseError) {
                categoryLoaded = false
            }
        })
    }

    // Load Doctors Function (This fixes the "loadDoctors" error)
    fun loadDoctors(force: Boolean = false){
        if(doctorsLoaded && !force) return
        doctorsLoaded = true
        val ref = db.getReference("Doctors") // Ensure your Firebase node is named "Doctors"

        ref.addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot){
                val items = mutableListOf<doctor>()
                for(child in snapshot.children){
                    child.getValue(doctor::class.java)?.let { items.add(it) }
                }
                _doctors.value = items
            }
            override fun onCancelled(error: DatabaseError) {
                doctorsLoaded = false
            }
        })
    }
}