/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
function showMessage(tipo, mensaje) {
    $("#msg-success").hide();
    $("#msg-warning").hide();
    $("#msg-error").hide();
    $("#msg-info").hide();

    if (tipo === 'info') { // 1
        $("#msg-info").show();

        if (mensaje.length > 0) {
            $("#txtMsjInf").text(mensaje);
            $('html, body').animate({ scrollTop: $('#msg-info').offset().top }, 'slow');
        }
    }
    else if (tipo === 'warning') { // 2
        $("#msg-warning").show();

        if (mensaje.length > 0) {
            $("#txtMsjAdvrt").text(mensaje);
            $('html, body').animate({ scrollTop: $('#msg-warning').offset().top }, 'slow');
        }
    }
    else if (tipo === 'success') { // 3
        $("#msg-success").show();

        if (mensaje.length > 0) {
            $("#txtMsjExito").text(mensaje);
            $('html, body').animate({ scrollTop: $('#msg-success').offset().top }, 'slow');
        }
    }
    else if (tipo === 'danger') { // 4
        $("#msg-error").show();

        if (mensaje.length > 0) {
            $("#txtMsjError").text(mensaje);
            $('html, body').animate({ scrollTop: $('#msg-error').offset().top }, 'slow');
        }
    }
}

window.setTimeout(function () {
    $(".alert").fadeTo(100, 0).slideUp(500, function () {
        $(this).hide();
    });    
}, 5000);