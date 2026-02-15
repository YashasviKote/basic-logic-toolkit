function evenOdd() {
    let n = Number(document.getElementById("num").value);
    show(n % 2 === 0 ? "Even Number" : "Odd Number");
}

function reverseString() {
    let s = document.getElementById("text").value;
    let rev = "";
    for (let i = s.length - 1; i >= 0; i--) rev += s[i];
    show("Reversed: " + rev);
}

function arraySum() {
    let arr = document.getElementById("arr").value.split(",").map(Number);
    let sum = 0;
    for (let x of arr) sum += x;
    show("Array Sum: " + sum);
}

function grade() {
    let m1 = Number(document.getElementById("m1").value);
    let m2 = Number(document.getElementById("m2").value);
    let m3 = Number(document.getElementById("m3").value);

    let p = (m1 + m2 + m3) / 3;
    let g = p >= 90 ? "A" :
            p >= 75 ? "B" :
            p >= 60 ? "C" :
            p >= 40 ? "D" : "Fail";

    show("Percentage: " + p.toFixed(2) + "% | Grade: " + g);
}

function show(msg) {
    document.getElementById("result").innerText = msg;
}
