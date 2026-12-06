
Algoritmo Ej307_gestion_biblioteca
	Definir n_lectores, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_lectores Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_lectores = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos lectores existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_lectores = ConvertirANumero(entrada)
	
	Para contador_lectores = 1 Hasta n_lectores Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 0 y 30 libros"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados + 1
			
			Repetir
				Escribir "Ingrese la cantidad de libros prestados del registro ", cantidad_registros_validados
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 0 O registro > 30) Hacer
				Escribir "ERROR: valor fuera del rango."
				
				Repetir
					Escribir "Ingrese nuevamente el registro ", cantidad_registros_validados
					Leer entrada
				Hasta Que entrada <> ""
				
				registro = ConvertirANumero(entrada)
				cantidad_registros_rechazados = cantidad_registros_rechazados + 1
			FinMientras
			
			Si cantidad_registros_validados = 1 Entonces
				mayor_val = registro
				menor_val = registro
			SiNo
				Si registro > mayor_val Entonces
					mayor_val = registro
				SiNo
					Si registro < menor_val Entonces
						menor_val = registro
					FinSi
				FinSi
			FinSi
			
			total_procesado = total_procesado + registro
		FinPara
		
		promedio = total_procesado / 5
		
		Si (promedio >= 25 Y promedio <= 30) Entonces
			clasificacion_final = "Prestamo muy alto"
		FinSi
		
		Si (promedio >= 20 Y promedio < 25) Entonces
			clasificacion_final = "Prestamo alto"
		FinSi
		
		Si (promedio >= 15 Y promedio < 20) Entonces
			clasificacion_final = "Prestamo moderado"
		FinSi
		
		Si (promedio >= 10 Y promedio < 15) Entonces
			clasificacion_final = "Prestamo bajo"
		FinSi
		
		Si (promedio >= 0 Y promedio < 10) Entonces
			clasificacion_final = "Prestamo muy bajo"
		FinSi
		
		Escribir "-------- Lector ", contador_lectores, " --------"
		Escribir "-------- Separados en grupos de 5 registros --------"
		Escribir "TOTAL PROCESADO: ", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE LIBROS PRESTADOS: ", promedio
		Escribir "MAYOR CANTIDAD DE LIBROS PRESTADOS: ", mayor_val
		Escribir "MENOR CANTIDAD DE LIBROS PRESTADOS: ", menor_val
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
