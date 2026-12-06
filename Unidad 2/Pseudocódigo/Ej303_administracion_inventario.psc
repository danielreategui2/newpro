
Algoritmo Ej303_administracion_inventario
	Definir n_productos, i, registro, total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados, mayor_val, menor_val, contador_productos Como Entero
	Definir promedio Como Real
	Definir clasificacion_final, entrada Como Cadena
	
	n_productos = 0
	registro = 0
	promedio = 0.0
	entrada = ""
	clasificacion_final = ""
	
	Repetir
		Escribir "Ingrese cuantos productos existen: "
		Leer entrada
	Hasta Que (entrada <> "")
	
	n_productos = ConvertirANumero(entrada)
	
	Para contador_productos = 1 Hasta n_productos Con Paso 1 Hacer
		
		total_procesado = 0
		mayor_val = 0
		menor_val = 0
		cantidad_registros_validados = 0
		cantidad_registros_rechazados = 0
		
		Escribir "El registro tiene que contener un valor entre 0 y 1000 unidades"
		
		Para i = 1 Hasta 5 Con Paso 1 Hacer
			cantidad_registros_validados = cantidad_registros_validados + 1
			
			Repetir
				Escribir "Ingrese el stock del registro ", cantidad_registros_validados
				Leer entrada
			Hasta Que entrada <> ""
			
			registro = ConvertirANumero(entrada)
			
			Mientras (registro < 0 O registro > 1000) Hacer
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
			clasificacion_final = "Stock alto"
		FinSi
		
		Si (promedio >= 600 Y promedio < 800) Entonces
			clasificacion_final = "Stock suficiente"
		FinSi
		
		Si (promedio >= 400 Y promedio < 600) Entonces
			clasificacion_final = "Stock moderado"
		FinSi
		
		Si (promedio >= 200 Y promedio < 400) Entonces
			clasificacion_final = "Stock bajo"
		FinSi
		
		Si (promedio >= 0 Y promedio < 200) Entonces
			clasificacion_final = "Stock critico"
		FinSi
		
		Escribir "-------- Producto ", contador_productos, " --------"
		Escribir "-------- Separados en grupos de 5 registros --------"
		Escribir "TOTAL PROCESADO: ", total_procesado
		Escribir "CANTIDAD DE REGISTROS VALIDOS: ", cantidad_registros_validados
		Escribir "CANTIDAD DE REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
		Escribir "PROMEDIO DE STOCK: ", promedio
		Escribir "MAYOR VALOR DE STOCK: ", mayor_val
		Escribir "MENOR VALOR DE STOCK: ", menor_val
		Escribir "CLASIFICACION FINAL: ", clasificacion_final
		
	FinPara
	
FinAlgoritmo
