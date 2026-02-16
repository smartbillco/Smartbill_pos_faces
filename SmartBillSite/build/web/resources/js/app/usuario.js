/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
var currentEvent;
$(document).ready(function () {
    $('[data-toggle="tooltip"]').tooltip();     
});

$(document).ready(function() {
    $('#data-table-basic').DataTable();
} );

$(".text").blur(function(){   
   $('label[class="daniel"]').addClass('active')
});

function mostrarModal(data){    
    if (data.status === "success") {        
        $('#modalContactForm').modal('show');
    }
}

function mostrarRegistrarUsr(data){    
    if (data.status === "success") {        
        $('#l-login').removeClass('toggled');
        $('#l-register').addClass('toggled');
    }
}

function mostrarRegistrarEmp(data){
    if (data.status === "success") {        
        $('#l-login').removeClass('toggled');        
        $('#2-register').addClass('toggled');
    }
}

function mostrarMensaje(data){
    if (data.status === "success") {        
        $('#grow').click();
    }
}

function aplicarEfecto(img){
    var animation = "tada";
    var cardImg = $("#" + img.id);
    animationDuration = 1200;

    cardImg.removeAttr('class');
    cardImg.addClass('animated '+animation);

    setTimeout(function(){
        cardImg.removeClass(animation);
    }, animationDuration);
}