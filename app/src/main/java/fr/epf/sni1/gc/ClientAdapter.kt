package fr.epf.sni1.gc

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import fr.epf.sni1.gc.model.Client

/*
class ClientVIewHolder extends RecyclerVIew.ViewHolder{

    public ClientVIewHOlder(View view){
        super(view)
    }
}
*/

class ClientViewHolder(view : View) : RecyclerView.ViewHolder(view)

class ClientAdapter(val clients : List<Client>) : RecyclerView.Adapter<ClientViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ClientViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.client_card_view, parent, false)
        return ClientViewHolder(view)
    }

    override fun onBindViewHolder(vh: ClientViewHolder, position: Int) {
        val client = clients.get(position)

        vh.itemView.apply {
            val clientTextview = findViewById<TextView>(R.id.card_client_textview)
            clientTextview.text = client.getName()

            val imageView = findViewById<ImageView>(R.id.card_client_imageview)
            Glide.with(context).load(client.imageUri).into(imageView)

            click {
                val intent =
                    Intent(context, DetailsClientActivity::class.java)
                intent.putExtra("client_selected", client.getName())
                context.startActivity(intent)
            }
        }
    }

    override fun getItemCount() = clients.size
}


fun View.click(action : (View) -> Unit){
    Log.d("CLICK", "click sur la view ${id} ")
    setOnClickListener(action)
}