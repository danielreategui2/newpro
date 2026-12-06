
Algoritmo Ej306_sistema_transporte
	Definir n_conductores, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_conductores Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_conductores = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos conductores existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_conductores = ConvertirANumero(entrada)
	
	Para contador_conductores = 1 Hasta n_conductores Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 1 y 500 kilometros"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados + 1
			
			Repetir
				Escribir "Ingrese la distancia recorrida del registro ", cantidad_registros_validados
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 1 O registro > 500) Hacer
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
		
		Si (promedio >= 400 Y promedio <= 500) Entonces
			clasificacion_final = "Distancia muy alta"
		FinSi
		
		Si (promedio >= 300 Y promedio < 400) Entonces
			clasificacion_final = "Distancia alta"
		FinSi
		
		Si (promedio >= 200 Y promedio < 300) Entonces
			clasificacion_final = "Distancia moderada"
		FinSi
		
		Si (promedio >= 100 Y promedio < 200) Entonces
			clasificacion_final = "Distancia baja"
		FinSi
		
		Si (promedio >= 1 Y promedio < 100) Entonces
			clasificacion_final = "Distancia muy baja"
		FinSi
		
		Escribir "-------- Conductor ", contador_conductores, " --------"
		Escribir "-------- Separados en grupos de 5 registros --------"
		Escribir "TOTAL PROCESADO: ", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE DISTANCIA RECORRIDA: ", promedio
		Escribir "MAYOR DISTANCIA RECORRIDA: ", mayor_val
		Escribir "MENOR DISTANCIA RECORRIDA: ", menor_val
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
