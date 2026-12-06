
Algoritmo Ej309_sistema_hospitalario
	Definir n_pacientes, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_pacientes Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_pacientes = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos pacientes existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_pacientes = ConvertirANumero(entrada)
	
	Para contador_pacientes = 1 Hasta n_pacientes Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 1 y 100"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			
			Repetir
				Escribir "Ingrese el nivel de prioridad del registro ", i, ": "
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 1 O registro > 100) Hacer
				Escribir "ERROR: valor fuera del rango."
				
				Repetir
					Escribir "Ingrese nuevamente el registro ", i, ": "
					Leer entrada
				Hasta Que entrada <> ""
				
				registro = ConvertirANumero(entrada)
				cantidad_registros_rechazados = cantidad_registros_rechazados + 1
			FinMientras
			
			cantidad_registros_validados = cantidad_registros_validados + 1
			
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
		
		Si (promedio >= 80 Y promedio <= 100) Entonces
			clasificacion_final = "Prioridad critica"
		FinSi
		
		Si (promedio >= 60 Y promedio < 80) Entonces
			clasificacion_final = "Prioridad alta"
		FinSi
		
		Si (promedio >= 40 Y promedio < 60) Entonces
			clasificacion_final = "Prioridad moderada"
		FinSi
		
		Si (promedio >= 20 Y promedio < 40) Entonces
			clasificacion_final = "Prioridad baja"
		FinSi
		
		Si (promedio >= 1 Y promedio < 20) Entonces
			clasificacion_final = "Prioridad muy baja"
		FinSi
		
		Escribir "-------- Paciente ", contador_pacientes, " --------"
		Escribir "-------- Separados en lotes de 5 registros --------"
		Escribir "TOTAL PROCESADO: ", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE PRIORIDAD: ", promedio
		Escribir "MAYOR VALOR DE REGISTRO INGRESADO: ", mayor_val
		Escribir "MENOR VALOR DE REGISTRO INGRESADO: ", menor_val
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
