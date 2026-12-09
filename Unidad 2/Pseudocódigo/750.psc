
Algoritmo Ej300_sistema_distribucion_logistica
	Definir n_nuevos, i, j, registro Como Entero
	Definir total_rep, total_procesado Como Entero
	Definir cantidad_registros_validados, cantidad_registros_rechazados Como Entero
	Definir mayor_val, menor_val, total_especiales Como Entero
	Definir auxiliar Como Entero
	
	Definir mayor_total, menor_total, rep_mayor, rep_menor Como Entero
	Definir max_general, min_general, rep_max_reg, rep_min_reg Como Entero
	Definir rep_prom_mayor, rep_prom_menor Como Entero
	
	Definir total_general, rechazados_general, especiales_general Como Entero
	Definir cont_excelente, cont_bueno, cont_regular Como Entero
	Definir cont_malo, cont_deficiente Como Entero
	
	Definir mayor_promedio, menor_promedio Como Real
	Definir promedio, promedio_general Como Real
	Definir porc_especiales, porc_rechazados Como Real
	
	Definir clasificacion_final, entrada Como Cadena
	
	Definir total_arr, mayor_arr, menor_arr Como Entero
	Definir validados_arr, rechazados_arr, especiales_arr Como Entero
	Definir promedio_arr Como Real
	Definir clasificacion_arr Como Cadena
	
	Dimension total_arr[1000]
	Dimension mayor_arr[1000]
	Dimension menor_arr[1000]
	Dimension validados_arr[1000]
	Dimension rechazados_arr[1000]
	Dimension especiales_arr[1000]
	Dimension promedio_arr[1000]
	Dimension clasificacion_arr[1000]
	
	total_rep = 0
	total_general = 0
	rechazados_general = 0
	especiales_general = 0
	
	cont_excelente = 0
	cont_bueno = 0
	cont_regular = 0
	cont_malo = 0
	cont_deficiente = 0
	
	auxiliar = 1
	
	Repetir
		Segun auxiliar Hacer
			
			1:
				Si total_rep = 0 Entonces
					Escribir "Ingrese cuantos repartidores existen: "
				SiNo
					Escribir "Ingrese cuantos repartidores adicionales desea ingresar: "
				FinSi
				
				Repetir
					Leer entrada
				Hasta Que entrada <> ""
				
				n_nuevos = ConvertirANumero(entrada)
				
				Mientras n_nuevos <= 0 O total_rep + n_nuevos > 1000 Hacer
					Escribir "ERROR: Ingrese una cantidad mayor a cero."
					Escribir "No puede superar los 1000 repartidores."
					Leer entrada
					n_nuevos = ConvertirANumero(entrada)
				FinMientras
				
				Para j = 1 Hasta n_nuevos Hacer
					
					total_rep = total_rep + 1
					
					total_procesado = 0
					mayor_val = 0
					menor_val = 0
					cantidad_registros_validados = 0
					cantidad_registros_rechazados = 0
					total_especiales = 0
					
					Escribir ""
					Escribir "========== REPARTIDOR ", total_rep, " =========="
					Escribir "Ingrese los 50 registros de paquetes."
					Escribir "El rango permitido es de 0 a 500 paquetes."
					
					Para i = 1 Hasta 50 Hacer
						
						Repetir
							Escribir "Ingrese los paquetes del registro ", i, ": "
							Leer entrada
						Hasta Que entrada <> ""
						
						registro = ConvertirANumero(entrada)
						
						Mientras registro < 0 O registro > 500 Hacer
							Escribir "ERROR: Valor fuera del rango."
							cantidad_registros_rechazados = cantidad_registros_rechazados + 1
							
							Repetir
								Escribir "Ingrese nuevamente los paquetes del registro ", i, ": "
								Leer entrada
							Hasta Que entrada <> ""
							
							registro = ConvertirANumero(entrada)
						FinMientras
						
						cantidad_registros_validados = cantidad_registros_validados + 1
						
						// Detectar valores extremos
						Si i = 1 Entonces
							mayor_val = registro
							menor_val = registro
						SiNo
							Si registro > mayor_val Entonces
								mayor_val = registro
							FinSi
							
							Si registro < menor_val Entonces
								menor_val = registro
							FinSi
						FinSi
						
						// Acumular paquetes del repartidor
						total_procesado = total_procesado + registro
						
						// Detectar registros especiales
						Si registro = 500 Entonces
							total_especiales = total_especiales + 1
						FinSi
						
					FinPara
					
					promedio = total_procesado / 50
					
					// Clasificacion del repartidor
					Si promedio >= 400 Entonces
						clasificacion_final = "Excelente"
						cont_excelente = cont_excelente + 1
					SiNo
						Si promedio >= 300 Entonces
							clasificacion_final = "Bueno"
							cont_bueno = cont_bueno + 1
						SiNo
							Si promedio >= 200 Entonces
								clasificacion_final = "Regular"
								cont_regular = cont_regular + 1
							SiNo
								Si promedio >= 100 Entonces
									clasificacion_final = "Malo"
									cont_malo = cont_malo + 1
								SiNo
									clasificacion_final = "Deficiente"
									cont_deficiente = cont_deficiente + 1
								FinSi
							FinSi
						FinSi
					FinSi
					
					// Guardar resultados en los arreglos
					total_arr[total_rep] = total_procesado
					mayor_arr[total_rep] = mayor_val
					menor_arr[total_rep] = menor_val
					validados_arr[total_rep] = cantidad_registros_validados
					rechazados_arr[total_rep] = cantidad_registros_rechazados
					especiales_arr[total_rep] = total_especiales
					promedio_arr[total_rep] = promedio
					clasificacion_arr[total_rep] = clasificacion_final
					
					// Acumuladores generales
					total_general = total_general + total_procesado
					rechazados_general = rechazados_general + cantidad_registros_rechazados
					especiales_general = especiales_general + total_especiales
					
					// Resumen parcial
					Escribir ""
					Escribir "-------- RESUMEN DEL REPARTIDOR ", total_rep, " --------"
					Escribir "TOTAL DE PAQUETES PROCESADOS: ", total_procesado
					Escribir "REGISTROS VALIDOS: ", cantidad_registros_validados
					Escribir "REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
					Escribir "REGISTROS ESPECIALES: ", total_especiales
					Escribir "PROMEDIO: ", promedio
					Escribir "MAYOR VALOR: ", mayor_val
					Escribir "MENOR VALOR: ", menor_val
					Escribir "CLASIFICACION FINAL: ", clasificacion_final
					
				FinPara
				
			2:
				Si total_rep = 0 Entonces
					Escribir "No existen repartidores registrados."
				SiNo
					Escribir ""
					Escribir "========== RESUMEN GENERAL DE REPARTIDORES =========="
					
					Para i = 1 Hasta total_rep Hacer
						Escribir ""
						Escribir "-------- REPARTIDOR ", i, " --------"
						Escribir "TOTAL DE PAQUETES: ", total_arr[i]
						Escribir "REGISTROS VALIDOS: ", validados_arr[i]
						Escribir "REGISTROS RECHAZADOS: ", rechazados_arr[i]
						Escribir "REGISTROS ESPECIALES: ", especiales_arr[i]
						Escribir "PROMEDIO: ", promedio_arr[i]
						Escribir "MAYOR VALOR: ", mayor_arr[i]
						Escribir "MENOR VALOR: ", menor_arr[i]
						Escribir "CLASIFICACION: ", clasificacion_arr[i]
					FinPara
					
					// Inicializar comparaciones
					mayor_total = total_arr[1]
					menor_total = total_arr[1]
					rep_mayor = 1
					rep_menor = 1
					
					max_general = mayor_arr[1]
					min_general = menor_arr[1]
					rep_max_reg = 1
					rep_min_reg = 1
					
					mayor_promedio = promedio_arr[1]
					menor_promedio = promedio_arr[1]
					rep_prom_mayor = 1
					rep_prom_menor = 1
					
					// Comparar resultados entre repartidores
					Para i = 2 Hasta total_rep Hacer
						
						Si total_arr[i] > mayor_total Entonces
							mayor_total = total_arr[i]
							rep_mayor = i
						FinSi
						
						Si total_arr[i] < menor_total Entonces
							menor_total = total_arr[i]
							rep_menor = i
						FinSi
						
						// Comparar registros individuales
						Si mayor_arr[i] > max_general Entonces
							max_general = mayor_arr[i]
							rep_max_reg = i
						FinSi
						
						Si menor_arr[i] < min_general Entonces
							min_general = menor_arr[i]
							rep_min_reg = i
						FinSi
						
						// Comparar promedios
						Si promedio_arr[i] > mayor_promedio Entonces
							mayor_promedio = promedio_arr[i]
							rep_prom_mayor = i
						FinSi
						
						Si promedio_arr[i] < menor_promedio Entonces
							menor_promedio = promedio_arr[i]
							rep_prom_menor = i
						FinSi
						
					FinPara
					
					// Calcular estadisticas generales
					promedio_general = total_general / (total_rep * 50)
					porc_especiales = (especiales_general / (total_rep * 50)) * 100
					porc_rechazados = (rechazados_general / ((total_rep * 50) + rechazados_general)) * 100
					
					Escribir ""
					Escribir "========== ESTADISTICAS GENERALES =========="
					Escribir "TOTAL DE REPARTIDORES: ", total_rep
					Escribir "TOTAL GENERAL DE PAQUETES: ", total_general
					Escribir "PROMEDIO GENERAL POR REGISTRO: ", promedio_general
					
					Escribir ""
					Escribir "========== VALORES EXTREMOS =========="
					Escribir "MAYOR REGISTRO: ", max_general
					Escribir "PERTENECE AL REPARTIDOR: ", rep_max_reg
					Escribir "MENOR REGISTRO: ", min_general
					Escribir "PERTENECE AL REPARTIDOR: ", rep_min_reg
					
					Escribir ""
					Escribir "========== PORCENTAJES =========="
					Escribir "REGISTROS ESPECIALES: ", especiales_general
					Escribir "PORCENTAJE DE ESPECIALES: ", porc_especiales, "%"
					Escribir "REGISTROS RECHAZADOS: ", rechazados_general
					Escribir "PORCENTAJE DE RECHAZADOS: ", porc_rechazados, "%"
					
					Escribir ""
					Escribir "========== CLASIFICACIONES =========="
					Escribir "EXCELENTE: ", cont_excelente
					Escribir "BUENO: ", cont_bueno
					Escribir "REGULAR: ", cont_regular
					Escribir "MALO: ", cont_malo
					Escribir "DEFICIENTE: ", cont_deficiente
					
					Escribir ""
					Escribir "========== COMPARACION DE TOTALES =========="
					Escribir "MAYOR TOTAL: REPARTIDOR ", rep_mayor
					Escribir "CANTIDAD: ", mayor_total
					Escribir "MENOR TOTAL: REPARTIDOR ", rep_menor
					Escribir "CANTIDAD: ", menor_total
					
					Escribir ""
					Escribir "========== COMPARACION DE PROMEDIOS =========="
					Escribir "MAYOR PROMEDIO: REPARTIDOR ", rep_prom_mayor
					Escribir "PROMEDIO: ", mayor_promedio
					Escribir "MENOR PROMEDIO: REPARTIDOR ", rep_prom_menor
					Escribir "PROMEDIO: ", menor_promedio
					
				FinSi
				
			3:
				Escribir "Operacion finalizada."
				
			De Otro Modo:
				Escribir "ERROR: Opcion no valida."
				
		FinSegun
		
		Si auxiliar <> 3 Entonces
			Escribir ""
			Escribir "========== MENU PRINCIPAL =========="
			Escribir "1) Ingresar mas repartidores"
			Escribir "2) Mostrar resumenes de todos los repartidores"
			Escribir "3) Salir"
			Escribir "Seleccione una opcion: "
			Leer auxiliar
		FinSi
		
	Hasta Que auxiliar = 3
	
	Escribir "Fin de la operacion."
	
FinAlgoritmo

