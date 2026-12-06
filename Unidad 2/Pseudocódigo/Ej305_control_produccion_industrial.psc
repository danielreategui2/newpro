
Algoritmo Ej305_control_produccion_industrial
	Definir n_operarios, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_operarios Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_operarios = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos operarios existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_operarios = ConvertirANumero(entrada)
	
	Para contador_operarios = 1 Hasta n_operarios Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 10 y 2000 unidades"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados + 1
			
			Repetir
				Escribir "Ingrese la produccion del registro ", cantidad_registros_validados
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 10 O registro > 2000) Hacer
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
		
		Si (promedio >= 1600 Y promedio <= 2000) Entonces
			clasificacion_final = "Produccion excelente"
		FinSi
		
		Si (promedio >= 1200 Y promedio < 1600) Entonces
			clasificacion_final = "Produccion muy buena"
		FinSi
		
		Si (promedio >= 800 Y promedio < 1200) Entonces
			clasificacion_final = "Produccion buena"
		FinSi
		
		Si (promedio >= 400 Y promedio < 800) Entonces
			clasificacion_final = "Produccion regular"
		FinSi
		
		Si (promedio >= 10 Y promedio < 400) Entonces
			clasificacion_final = "Produccion deficiente"
		FinSi
		
		Escribir "-------- Operario ", contador_operarios, " --------"
		Escribir "-------- Separados en grupos de 5 registros --------"
		Escribir "TOTAL PROCESADO: ", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE PRODUCCION: ", promedio
		Escribir "MAYOR VALOR DE PRODUCCION: ", mayor_val
		Escribir "MENOR VALOR DE PRODUCCION: ", menor_val
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
