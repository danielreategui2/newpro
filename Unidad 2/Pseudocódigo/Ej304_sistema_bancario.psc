
Algoritmo Ej304_sistema_bancario
	Definir n_clientes, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_clientes Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_clientes = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos clientes existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_clientes = ConvertirANumero(entrada)
	
	Para contador_clientes = 1 Hasta n_clientes Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 0 y 10000 dolares"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados + 1
			
			Repetir
				Escribir "Ingrese el saldo del registro ", cantidad_registros_validados
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 0 O registro > 10000) Hacer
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
		
		Si (promedio >= 8000 Y promedio <= 10000) Entonces
			clasificacion_final = "Saldo muy alto"
		FinSi
		
		Si (promedio >= 6000 Y promedio < 8000) Entonces
			clasificacion_final = "Saldo alto"
		FinSi
		
		Si (promedio >= 4000 Y promedio < 6000) Entonces
			clasificacion_final = "Saldo medio"
		FinSi
		
		Si (promedio >= 2000 Y promedio < 4000) Entonces
			clasificacion_final = "Saldo bajo"
		FinSi
		
		Si (promedio >= 0 Y promedio < 2000) Entonces
			clasificacion_final = "Saldo muy bajo"
		FinSi
		
		Escribir "-------- Cliente ", contador_clientes, " --------"
		Escribir "-------- Separados en grupos de 5 registros --------"
		Escribir "TOTAL PROCESADO: ", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE SALDOS: ", promedio
		Escribir "MAYOR VALOR DE SALDO: ", mayor_val
		Escribir "MENOR VALOR DE SALDO: ", menor_val
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
