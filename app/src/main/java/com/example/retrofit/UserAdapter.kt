package com.example.retrofit
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class UserAdapter(private val userList:List<User>):
        RecyclerView.Adapter<UserAdapter.UserViewHolder>() {
    class UserViewHolder(itemView:View):RecyclerView.ViewHolder(itemView){
        val tvId:TextView=itemView.findViewById(R.id.tvId)
        val tvName:TextView=itemView.findViewById(R.id.tvName)
        val tvUsername:TextView=itemView.findViewById(R.id.tvUsername)
        val tvEmail:TextView=itemView.findViewById(R.id.tvEmail)
    }
    override fun onCreateViewHolder(parent:ViewGroup,viewType:Int):UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return UserViewHolder (view)
    }
    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user=userList[position]
        holder.tvId.text="ID:${user.id}"
        holder.tvName.text="Name:${user.name}"
        holder.tvUsername.text="Username:${user.username}"
        holder.tvEmail.text="Email:${user.email}"
    }
    override fun getItemCount():Int=userList.size
}