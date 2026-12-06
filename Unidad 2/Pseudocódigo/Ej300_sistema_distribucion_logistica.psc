//< >
Algoritmo Ej300_sistema_distribucion_logistica
	Definir n_repartidores, i, registro, total_procesado, cantidad_registros_validados como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_repartidores Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada como Cadena
	
	n_repartidores = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos repartidores existen: "
		Leer entrada
	Hasta Que (entrada <>"")
	
	n_repartidores = ConvertirANumero(entrada)
	
	para contador_repartidores = 1 hasta n_repartidores Con Paso 1 hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 0 y 500"
		para i=1 hasta 50 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados+1
			
			Repetir
				Escribir "Ingrese el valor del registro ", cantidad_registros_validados
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 0 o registro > 500) Hacer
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
		
		promedio = total_procesado/50
		
		si (promedio >=400 y promedio <= 500) Entonces
			clasificacion_final = "Excelente"
		FinSi
		
		si (promedio >=300 y promedio < 400) Entonces
			clasificacion_final = "Bueno"
		FinSi
		
		si (promedio >=200 y promedio < 300) Entonces
			clasificacion_final = "Regular"
		FinSi
		
		si (promedio >=100 y promedio < 200) Entonces
			clasificacion_final = "Malo"
		FinSi
		
		si (promedio >=0 y promedio < 100) Entonces
			clasificacion_final = "Deficiente"
		FinSi
		
		Escribir "-------- Grupo ", contador_repartidores," --------"
		Escribir "-------- Separados en lotes de 50 registros --------"
		Escribir "TOTAL PROCESADOS:", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE REGISTROS INGRESADOS: ", promedio
		Escribir "MAYOR VALOR DE REGISTRO INGRESADO: ", mayor_val
		Escribir "MENOR VALOR DE REGISTRO INGRESADO: ", menor_val
		Escribir "CLASIFICACIÓN FINAL: ", clasificacion_final
	FinPara
FinAlgoritmo