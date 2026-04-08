package com.example.retrofit

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.util.Log
class MainActivity : AppCompatActivity(){
    private lateinit var recyclerView:RecyclerView
    override fun onCreate(savedInstanceState:Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        recyclerView=findViewById(R.id.recyclerView)
        recyclerView.layoutManager=LinearLayoutManager(this)
        fetchUsers()
    }
    private fun fetchUsers(){
        RetrofitInstance.api.getUsers().enqueue(object:Callback<List<User>>{
            override fun onResponse(
                call:Call<List<User>>,
                response:Response<List<User>>
            ){
                if(response.isSuccessful){
                    val userList=response.body()!!
                    recyclerView.adapter=UserAdapter(userList)
                }
            }
            override fun onFailure(call:Call<List<User>>,t:Throwable){
                Toast.makeText(this@MainActivity,
                    "Error: ${t.message}",
                    Toast.LENGTH_LONG).show()
            }
        })
    }
}