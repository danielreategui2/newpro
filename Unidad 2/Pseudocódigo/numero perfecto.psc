//< >
Algoritmo Número_perfecto
	Definir num, i, num_perfecto, contador Como Entero
	num = 0
	contador = 0
	Escribir "Ingrese un número"
	Leer num
	Mientras(num <= 0) Hacer
		Escribir "ERROR// ingrese un valor mayor a 0"
	FinMientras
	Para i = 1 hasta num Con Paso 1 Hacer
		contador = num
		num_perfecto = num mod contador
		num_perfecto = num_perfecto+num_perfecto
		Escribir "Número ", num_perfecto
	FinPara
	Si (num_perfecto = num) Entonces
		Escribir "El número es perfecto"
	SiNo
		Escribir "El número no es perfecto"
	FinSi
FinAlgoritmo
