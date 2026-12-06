Algoritmo Ej302_control_ventas_comerciales
	Definir n_vendedores, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_vendedores Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_vendedores = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos vendedores existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_vendedores = ConvertirANumero(entrada)
	
	Para contador_vendedores = 1 Hasta n_vendedores Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 100 y 5000 dolares"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados + 1
			
			Repetir
				Escribir "Ingrese el total vendido del registro ", cantidad_registros_validados
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 100 O registro > 5000) Hacer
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
		
		Si (promedio >= 4000 Y promedio <= 5000) Entonces
			clasificacion_final = "Excelente"
		FinSi
		
		Si (promedio >= 3000 Y promedio < 4000) Entonces
			clasificacion_final = "Muy bueno"
		FinSi
		
		Si (promedio >= 2000 Y promedio < 3000) Entonces
			clasificacion_final = "Bueno"
		FinSi
		
		Si (promedio >= 1000 Y promedio < 2000) Entonces
			clasificacion_final = "Regular"
		FinSi
		
		Si (promedio >= 100 Y promedio < 1000) Entonces
			clasificacion_final = "Deficiente"
		FinSi
		
		Escribir "-------- Vendedor ", contador_vendedores, " --------"
		Escribir "-------- Separados en grupos de 5 registros --------"
		Escribir "TOTAL PROCESADO: ", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE VENTAS: ", promedio
		Escribir "MAYOR VALOR DE VENTA: ", mayor_val
		Escribir "MENOR VALOR DE VENTA: ", menor_val
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
