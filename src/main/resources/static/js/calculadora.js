document.getElementById("btnCalcular").addEventListener("click", function () {

    const num1 = document.getElementById("num1").value.trim();
    const num2 = document.getElementById("num2").value.trim();
    const operacion = document.getElementById("operacion").value;
    const resultado = document.getElementById("resultado");
    const error = document.getElementById("error");

    error.textContent = "";
    resultado.textContent = "";

    const regex = /^-?\d+(\.\d+)?$/;

    if (!regex.test(num1)) {
        error.textContent = "Número 1 inválido.";
        return;
    }
    if (!regex.test(num2)) {
        error.textContent = "Número 2 inválido.";
        return;
    }

    const n1 = parseFloat(num1);
    const n2 = parseFloat(num2);

    let res = 0;

    switch (operacion) {
        case "sumar":
            res = n1 + n2;
            break;
        case "restar":
            res = n1 - n2;
            break;
        case "multiplicar":
            res = n1 * n2;
            break;
        case "dividir":
            if (n2 === 0) {
                error.textContent = "No se puede dividir entre 0.";
                return;
            }
            res = n1 / n2;
            break;
        default:
            error.textContent = "Operación no válida.";
            return;
    }

    resultado.textContent = "Resultado: " + res;
});
