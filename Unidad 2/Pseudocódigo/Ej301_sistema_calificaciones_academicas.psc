
Algoritmo Ej301_sistema_calificaciones_academicas
	Definir n_estudiantes, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_estudiantes Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_estudiantes = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos estudiantes existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_estudiantes = ConvertirANumero(entrada)
	
	Para contador_estudiantes = 1 Hasta n_estudiantes Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 0 y 100"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados + 1
			
			Repetir
				Escribir "Ingrese el valor del registro ", cantidad_registros_validados
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 0 O registro > 100) Hacer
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
		
		Si (promedio >= 90 Y promedio <= 100) Entonces
			clasificacion_final = "Excelente"
		FinSi
		
		Si (promedio >= 85 Y promedio < 90) Entonces
			clasificacion_final = "Muy bueno"
		FinSi
		
		Si (promedio >= 80 Y promedio < 85) Entonces
			clasificacion_final = "Bueno"
		FinSi
		
		Si (promedio >= 70 Y promedio < 80) Entonces
			clasificacion_final = "Regular"
		FinSi
		
		Si (promedio >= 0 Y promedio < 70) Entonces
			clasificacion_final = "Deficiente"
		FinSi
		
		Escribir "-------- Estudiante ", contador_estudiantes, " --------"
		Escribir "-------- Separados en grupos de 5 registros --------"
		Escribir "SUMA DE CALIFICACIONES: ", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE REGISTROS INGRESADOS: ", promedio
		Escribir "MAYOR VALOR DE REGISTRO INGRESADO: ", mayor_val
		Escribir "MENOR VALOR DE REGISTRO INGRESADO: ", menor_val
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
