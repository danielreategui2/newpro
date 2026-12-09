
Algoritmo Ej751_sistema_calificaciones_academicas
	Definir n_nuevos, i, j, registro Como Entero
	Definir total_est, total_procesado Como Entero
	Definir cantidad_registros_validados, cantidad_registros_rechazados Como Entero
	Definir mayor_val, menor_val, total_especiales Como Entero
	Definir auxiliar, periodo Como Entero
	Definir rechazados_est, especiales_est Como Entero
	
	Definir mayor_total, menor_total, est_mayor, est_menor Como Real
	Definir max_general, min_general, est_max_reg, est_min_reg Como Real
	Definir est_prom_mayor, est_prom_menor Como Entero
	
	Definir total_general, rechazados_general, especiales_general Como Real
	Definir cont_excelente, cont_muy_bueno, cont_bueno Como Entero
	Definir cont_regular, cont_deficiente Como Entero
	
	Definir promedio, promedio_1, promedio_2 Como Real
	Definir promedio_general, promedio_final Como Real
	Definir mayor_promedio, menor_promedio Como Real
	Definir porc_especiales, porc_rechazados Como Real
	
	Definir mayor_1, menor_1, mayor_2, menor_2 Como Real
	Definir total_1, total_2 Como Real
	
	Definir clasificacion_final, clasificacion_1, clasificacion_2 Como Cadena
	Definir comparacion, entrada Como Cadena
	
	Definir total_arr, rechazados_arr, especiales_arr Como Real
	Definir mayor_arr, menor_arr Como Real
	Definir promedio_1_arr, promedio_2_arr, promedio_arr Como Real
	Definir mayor_1_arr, menor_1_arr, mayor_2_arr, menor_2_arr Como Real
	Definir clasificacion_1_arr, clasificacion_2_arr, clasificacion_arr Como Cadena
	Definir comparacion_arr Como Cadena
	
	Dimension total_arr[1000]
	Dimension rechazados_arr[1000]
	Dimension especiales_arr[1000]
	Dimension mayor_arr[1000]
	Dimension menor_arr[1000]
	Dimension promedio_1_arr[1000]
	Dimension promedio_2_arr[1000]
	Dimension promedio_arr[1000]
	Dimension mayor_1_arr[1000]
	Dimension menor_1_arr[1000]
	Dimension mayor_2_arr[1000]
	Dimension menor_2_arr[1000]
	Dimension clasificacion_1_arr[1000]
	Dimension clasificacion_2_arr[1000]
	Dimension clasificacion_arr[1000]
	Dimension comparacion_arr[1000]
	
	total_est = 0
	total_general = 0
	rechazados_general = 0
	especiales_general = 0
	
	cont_excelente = 0
	cont_muy_bueno = 0
	cont_bueno = 0
	cont_regular = 0
	cont_deficiente = 0
	
	auxiliar = 1
	
	Repetir
		Segun auxiliar Hacer
			
			1:
				Si total_est = 0 Entonces
					Escribir "Ingrese cuantos estudiantes existen: "
				SiNo
					Escribir "Ingrese cuantos estudiantes adicionales desea ingresar: "
				FinSi
				
				Repetir
					Leer entrada
				Hasta Que entrada <> ""
				
				n_nuevos = ConvertirANumero(entrada)
				
				Mientras n_nuevos <= 0 O total_est + n_nuevos > 1000 Hacer
					Escribir "ERROR: Ingrese una cantidad mayor a cero."
					Escribir "No puede superar los 1000 estudiantes."
					Leer entrada
					n_nuevos = ConvertirANumero(entrada)
				FinMientras
				
				Para j = 1 Hasta n_nuevos Hacer
					
					total_est = total_est + 1
					
					total_1 = 0
					total_2 = 0
					rechazados_est = 0
					especiales_est = 0
					
					Escribir ""
					Escribir "========== ESTUDIANTE ", total_est, " =========="
					
					Para periodo = 1 Hasta 2 Hacer
						
						total_procesado = 0
						mayor_val = 0
						menor_val = 0
						cantidad_registros_validados = 0
						cantidad_registros_rechazados = 0
						total_especiales = 0
						
						Escribir ""
						Escribir "========== PERIODO ", periodo, " =========="
						Escribir "Ingrese las 5 calificaciones."
						Escribir "El rango permitido es de 0 a 100 puntos."
						
						Para i = 1 Hasta 5 Hacer
							
							Repetir
								Escribir "Ingrese la calificacion ", i, ": "
								Leer entrada
							Hasta Que entrada <> ""
							
							registro = ConvertirANumero(entrada)
							
							Mientras registro < 0 O registro > 100 Hacer
								Escribir "ERROR: Valor fuera del rango."
								cantidad_registros_rechazados = cantidad_registros_rechazados + 1
								
								Repetir
									Escribir "Ingrese nuevamente la calificacion ", i, ": "
									Leer entrada
								Hasta Que entrada <> ""
								
								registro = ConvertirANumero(entrada)
							FinMientras
							
							cantidad_registros_validados = cantidad_registros_validados + 1
							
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
							
							total_procesado = total_procesado + registro
							
							Si registro = 100 Entonces
								total_especiales = total_especiales + 1
							FinSi
							
						FinPara
						
						promedio = total_procesado / 5
						
						Si promedio >= 90 Entonces
							clasificacion_final = "Excelente"
						SiNo
							Si promedio >= 85 Entonces
								clasificacion_final = "Muy bueno"
							SiNo
								Si promedio >= 80 Entonces
									clasificacion_final = "Bueno"
								SiNo
									Si promedio >= 70 Entonces
										clasificacion_final = "Regular"
									SiNo
										clasificacion_final = "Deficiente"
									FinSi
								FinSi
							FinSi
						FinSi
						
						Si periodo = 1 Entonces
							total_1 = total_procesado
							promedio_1 = promedio
							mayor_1 = mayor_val
							menor_1 = menor_val
							clasificacion_1 = clasificacion_final
						SiNo
							total_2 = total_procesado
							promedio_2 = promedio
							mayor_2 = mayor_val
							menor_2 = menor_val
							clasificacion_2 = clasificacion_final
						FinSi
						
						rechazados_est = rechazados_est + cantidad_registros_rechazados
						especiales_est = especiales_est + total_especiales
						
						Escribir ""
						Escribir "-------- RESUMEN DEL PERIODO ", periodo, " --------"
						Escribir "SUMA DE CALIFICACIONES: ", total_procesado
						Escribir "REGISTROS VALIDOS: ", cantidad_registros_validados
						Escribir "REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
						Escribir "REGISTROS ESPECIALES: ", total_especiales
						Escribir "PROMEDIO: ", promedio
						Escribir "MAYOR CALIFICACION: ", mayor_val
						Escribir "MENOR CALIFICACION: ", menor_val
						Escribir "CLASIFICACION: ", clasificacion_final
						
					FinPara
					
					promedio_final = (promedio_1 + promedio_2) / 2
					
					Si promedio_2 > promedio_1 Entonces
						comparacion = "Mejoro su rendimiento"
					SiNo
						Si promedio_2 < promedio_1 Entonces
							comparacion = "Disminuyo su rendimiento"
						SiNo
							comparacion = "Mantuvo el mismo rendimiento"
						FinSi
					FinSi
					
					Si promedio_final >= 90 Entonces
						clasificacion_final = "Excelente"
						cont_excelente = cont_excelente + 1
					SiNo
						Si promedio_final >= 85 Entonces
							clasificacion_final = "Muy bueno"
							cont_muy_bueno = cont_muy_bueno + 1
						SiNo
							Si promedio_final >= 80 Entonces
								clasificacion_final = "Bueno"
								cont_bueno = cont_bueno + 1
							SiNo
								Si promedio_final >= 70 Entonces
									clasificacion_final = "Regular"
									cont_regular = cont_regular + 1
								SiNo
									clasificacion_final = "Deficiente"
									cont_deficiente = cont_deficiente + 1
								FinSi
							FinSi
						FinSi
					FinSi
					
					total_arr[total_est] = total_1 + total_2
					rechazados_arr[total_est] = rechazados_est
					especiales_arr[total_est] = especiales_est
					
					mayor_arr[total_est] = mayor_1
					menor_arr[total_est] = menor_1
					
					Si mayor_2 > mayor_arr[total_est] Entonces
						mayor_arr[total_est] = mayor_2
					FinSi
					
					Si menor_2 < menor_arr[total_est] Entonces
						menor_arr[total_est] = menor_2
					FinSi
					
					promedio_1_arr[total_est] = promedio_1
					promedio_2_arr[total_est] = promedio_2
					promedio_arr[total_est] = promedio_final
					
					mayor_1_arr[total_est] = mayor_1
					menor_1_arr[total_est] = menor_1
					mayor_2_arr[total_est] = mayor_2
					menor_2_arr[total_est] = menor_2
					
					clasificacion_1_arr[total_est] = clasificacion_1
					clasificacion_2_arr[total_est] = clasificacion_2
					clasificacion_arr[total_est] = clasificacion_final
					comparacion_arr[total_est] = comparacion
					
					total_general = total_general + total_1 + total_2
					rechazados_general = rechazados_general + rechazados_est
					especiales_general = especiales_general + especiales_est
					
					Escribir ""
					Escribir "========== RESUMEN DEL ESTUDIANTE ", total_est, " =========="
					Escribir "TOTAL DE CALIFICACIONES: ", total_1 + total_2
					Escribir "PROMEDIO PERIODO 1: ", promedio_1
					Escribir "PROMEDIO PERIODO 2: ", promedio_2
					Escribir "PROMEDIO GENERAL: ", promedio_final
					Escribir "REGISTROS RECHAZADOS: ", rechazados_est
					Escribir "REGISTROS ESPECIALES: ", especiales_est
					Escribir "MAYOR CALIFICACION: ", mayor_arr[total_est]
					Escribir "MENOR CALIFICACION: ", menor_arr[total_est]
					Escribir "CLASIFICACION PERIODO 1: ", clasificacion_1
					Escribir "CLASIFICACION PERIODO 2: ", clasificacion_2
					Escribir "CLASIFICACION GENERAL: ", clasificacion_final
					Escribir "COMPARACION: ", comparacion
					
				FinPara
				
			2:
				Si total_est = 0 Entonces
					Escribir "No existen estudiantes registrados."
				SiNo
					
					Escribir ""
					Escribir "========== RESUMEN DE TODOS LOS ESTUDIANTES =========="
					
					Para i = 1 Hasta total_est Hacer
						Escribir ""
						Escribir "-------- ESTUDIANTE ", i, " --------"
						Escribir "TOTAL DE CALIFICACIONES: ", total_arr[i]
						Escribir "PROMEDIO PERIODO 1: ", promedio_1_arr[i]
						Escribir "PROMEDIO PERIODO 2: ", promedio_2_arr[i]
						Escribir "PROMEDIO GENERAL: ", promedio_arr[i]
						Escribir "REGISTROS RECHAZADOS: ", rechazados_arr[i]
						Escribir "REGISTROS ESPECIALES: ", especiales_arr[i]
						Escribir "MAYOR CALIFICACION: ", mayor_arr[i]
						Escribir "MENOR CALIFICACION: ", menor_arr[i]
						Escribir "CLASIFICACION PERIODO 1: ", clasificacion_1_arr[i]
						Escribir "CLASIFICACION PERIODO 2: ", clasificacion_2_arr[i]
						Escribir "CLASIFICACION GENERAL: ", clasificacion_arr[i]
						Escribir "COMPARACION: ", comparacion_arr[i]
					FinPara
					
					mayor_total = total_arr[1]
					menor_total = total_arr[1]
					est_mayor = 1
					est_menor = 1
					
					max_general = mayor_arr[1]
					min_general = menor_arr[1]
					est_max_reg = 1
					est_min_reg = 1
					
					mayor_promedio = promedio_arr[1]
					menor_promedio = promedio_arr[1]
					est_prom_mayor = 1
					est_prom_menor = 1
					
					Para i = 2 Hasta total_est Hacer
						
						Si total_arr[i] > mayor_total Entonces
							mayor_total = total_arr[i]
							est_mayor = i
						FinSi
						
						Si total_arr[i] < menor_total Entonces
							menor_total = total_arr[i]
							est_menor = i
						FinSi
						
						Si mayor_arr[i] > max_general Entonces
							max_general = mayor_arr[i]
							est_max_reg = i
						FinSi
						
						Si menor_arr[i] < min_general Entonces
							min_general = menor_arr[i]
							est_min_reg = i
						FinSi
						
						Si promedio_arr[i] > mayor_promedio Entonces
							mayor_promedio = promedio_arr[i]
							est_prom_mayor = i
						FinSi
						
						Si promedio_arr[i] < menor_promedio Entonces
							menor_promedio = promedio_arr[i]
							est_prom_menor = i
						FinSi
						
					FinPara
					
					promedio_general = total_general / (total_est * 10)
					porc_especiales = (especiales_general / (total_est * 10)) * 100
					porc_rechazados = (rechazados_general / ((total_est * 10) + rechazados_general)) * 100
					
					Escribir ""
					Escribir "========== ESTADISTICAS GENERALES =========="
					Escribir "TOTAL DE ESTUDIANTES: ", total_est
					Escribir "TOTAL GENERAL DE CALIFICACIONES: ", total_general
					Escribir "PROMEDIO GENERAL: ", promedio_general
					Escribir "TOTAL DE REGISTROS RECHAZADOS: ", rechazados_general
					Escribir "TOTAL DE REGISTROS ESPECIALES: ", especiales_general
					
					Escribir ""
					Escribir "========== VALORES EXTREMOS =========="
					Escribir "MAYOR CALIFICACION: ", max_general
					Escribir "PERTENECE AL ESTUDIANTE: ", est_max_reg
					Escribir "MENOR CALIFICACION: ", min_general
					Escribir "PERTENECE AL ESTUDIANTE: ", est_min_reg
					
					Escribir ""
					Escribir "========== PORCENTAJES =========="
					Escribir "PORCENTAJE DE REGISTROS ESPECIALES: ", porc_especiales, "%"
					Escribir "PORCENTAJE DE REGISTROS RECHAZADOS: ", porc_rechazados, "%"
					
					Escribir ""
					Escribir "========== CLASIFICACIONES GENERALES =========="
					Escribir "EXCELENTE: ", cont_excelente
					Escribir "MUY BUENO: ", cont_muy_bueno
					Escribir "BUENO: ", cont_bueno
					Escribir "REGULAR: ", cont_regular
					Escribir "DEFICIENTE: ", cont_deficiente
					
					Escribir ""
					Escribir "========== COMPARACION DE TOTALES =========="
					Escribir "MAYOR TOTAL: ESTUDIANTE ", est_mayor
					Escribir "CANTIDAD: ", mayor_total
					Escribir "MENOR TOTAL: ESTUDIANTE ", est_menor
					Escribir "CANTIDAD: ", menor_total
					
					Escribir ""
					Escribir "========== COMPARACION DE PROMEDIOS =========="
					Escribir "MAYOR PROMEDIO: ESTUDIANTE ", est_prom_mayor
					Escribir "PROMEDIO: ", mayor_promedio
					Escribir "MENOR PROMEDIO: ESTUDIANTE ", est_prom_menor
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
			Escribir "1) Ingresar mas estudiantes"
			Escribir "2) Mostrar resultados y estadisticas"
			Escribir "3) Salir"
			Escribir "Seleccione una opcion: "
			Leer auxiliar
		FinSi
		
	Hasta Que auxiliar = 3
	
	Escribir "Fin de la operacion."
	
FinAlgoritmo
