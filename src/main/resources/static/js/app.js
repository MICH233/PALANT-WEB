// ================================
// PALANT SPORT
// app.js
// ================================

document.addEventListener("DOMContentLoaded", function () {

    console.log("PALANT SPORT iniciado");

    // Confirmar eliminación
    const eliminar = document.querySelectorAll(".btn-eliminar");

    eliminar.forEach(function(btn){

        btn.addEventListener("click",function(e){

            if(!confirm("¿Desea eliminar este registro?")){
                e.preventDefault();
            }

        });

    });

    // Confirmar pago
    const pago = document.getElementById("btnPago");

    if(pago){

        pago.addEventListener("click",function(){

            alert("Pago registrado correctamente.");

        });

    }

    // Mostrar contraseña
    const ver = document.getElementById("verClave");

    if(ver){

        ver.addEventListener("click",function(){

            const txt=document.getElementById("clave");

            if(txt.type==="password"){

                txt.type="text";

            }else{

                txt.type="password";

            }

        });

    }

});