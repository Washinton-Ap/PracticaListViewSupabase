package com.example.practicadelsdksupabaselistview.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CircleCrop
import com.example.practicadelsdksupabaselistview.Models.Alumno
import com.example.practicadelsdksupabaselistview.R

class AlumnoAdapter(
    context: Context,
    private val alumnos: ArrayList<Alumno>
) : ArrayAdapter<Alumno>(context, R.layout.item_alumno, alumnos) {

    private data class ViewHolder(
        val imgAlumno:   ImageView,
        val txtNombre:   TextView,
        val txtCorreo:   TextView,
        val txtTelefono: TextView
    )

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val holder: ViewHolder
        val view: View

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_alumno, parent, false)
            holder = ViewHolder(
                imgAlumno   = view.findViewById(R.id.imgAlumno),
                txtNombre   = view.findViewById(R.id.txtNombre),
                txtCorreo   = view.findViewById(R.id.txtCorreo),
                txtTelefono = view.findViewById(R.id.txtTelefono)
            )
            view.tag = holder
        } else {
            view   = convertView
            holder = convertView.tag as ViewHolder
        }

        val alumno = alumnos[position]
        holder.txtNombre.text   = alumno.nombres   ?: "Sin nombre"
        holder.txtCorreo.text   = alumno.correo    ?: "Sin correo"
        holder.txtTelefono.text = alumno.telefono  ?: "Sin teléfono"

        val fotoUrl = if (!alumno.foto.isNullOrBlank())
            "https://sga.uteq.edu.ec${alumno.foto}" else null

        Glide.with(context)
            .load(fotoUrl)
            .transform(CircleCrop())
            .placeholder(R.drawable.ic_person)
            .error(R.drawable.ic_person)
            .into(holder.imgAlumno)

        return view
    }

    override fun getCount(): Int = alumnos.size
    override fun getItem(position: Int): Alumno = alumnos[position]
}
