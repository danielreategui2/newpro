
Algoritmo Ej308_control_consumo_electrico
	Definir n_medidores, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_medidores Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_medidores = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos medidores existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_medidores = ConvertirANumero(entrada)
	
	Para contador_medidores = 1 Hasta n_medidores Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 1 y 1000"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados + 1
			
			Repetir
				Escribir "Ingrese el valor del registro ", cantidad_registros_validados, " en kWh: "
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 1 O registro > 1000) Hacer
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
		
		Si (promedio >= 800 Y promedio <= 1000) Entonces
			clasificacion_final = "Consumo muy alto"
		FinSi
		
		Si (promedio >= 600 Y promedio < 800) Entonces
			clasificacion_final = "Consumo alto"
		FinSi
		
		Si (promedio >= 400 Y promedio < 600) Entonces
			clasificacion_final = "Consumo moderado"
		FinSi
		
		Si (promedio >= 200 Y promedio < 400) Entonces
			clasificacion_final = "Consumo bajo"
		FinSi
		
		Si (promedio >= 1 Y promedio < 200) Entonces
			clasificacion_final = "Consumo muy bajo"
		FinSi
		
		Escribir "-------- Medidor ", contador_medidores, " --------"
		Escribir "-------- Separados en lotes de 5 registros --------"
		Escribir "TOTAL PROCESADO: ", total_procesado, " kWh"
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE CONSUMO: ", promedio, " kWh"
		Escribir "MAYOR VALOR DE REGISTRO INGRESADO: ", mayor_val, " kWh"
		Escribir "MENOR VALOR DE REGISTRO INGRESADO: ", menor_val, " kWh"
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
