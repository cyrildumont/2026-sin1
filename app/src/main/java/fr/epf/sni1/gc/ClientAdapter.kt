package fr.epf.sni1.gc

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import fr.epf.sni1.gc.model.Client
import fr.epf.sni1.gc.model.Gender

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
        val view = vh.itemView

        val clientTextview = view.findViewById<TextView>(R.id.card_client_textview)
        clientTextview.text = "${client.firstName} ${client.lastName}"

        val imageView = view.findViewById<ImageView>(R.id.card_client_imageview)
        imageView.setBackgroundResource(
            when(client.gender){
                Gender.MAN -> R.drawable.man
                Gender.WOMAN -> R.drawable.woman
            })
    }

    override fun getItemCount() = clients.size


}