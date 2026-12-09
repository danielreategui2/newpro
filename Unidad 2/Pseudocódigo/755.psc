
Algoritmo Ej755_control_produccion_industrial
	
	Definir n_nuevos, total_op, i, j, periodo, registro Como Entero
	Definir validados, rechazados, especiales Como Entero
	Definir total_procesado, total_1, total_2 Como Entero
	Definir mayor_val, menor_val, auxiliar Como Entero
	
	Definir total_general, validados_general, rechazados_general Como Entero
	Definir especiales_general, registros_general Como Entero
	Definir mayor_general, menor_general Como Entero
	Definir op_mayor, op_menor Como Entero
	Definir mayor_total, menor_total Como Entero
	
	Definir cont_excelente, cont_muy_bueno, cont_bueno Como Entero
	Definir cont_regular, cont_deficiente Como Entero
	
	Definir promedio, promedio_1, promedio_2 Como Real
	Definir promedio_final, promedio_general Como Real
	Definir mayor_promedio, menor_promedio Como Real
	Definir porc_especiales, porc_rechazados Como Real
	Definir diferencia Como Real
	
	Definir comparacion, clasificacion_final Como Cadena
	Definir clasificacion_1, clasificacion_2, entrada Como Cadena
	
	Definir produccion, total_periodo, promedio_periodo Como Real
	Definir mayor_periodo, menor_periodo Como Real
	Definir rechazados_periodo, especiales_periodo Como Entero
	Definir clasificacion_periodo Como Cadena
	
	Dimension produccion[1000,2,5]
	Dimension total_periodo[1000,2]
	Dimension promedio_periodo[1000,2]
	Dimension mayor_periodo[1000,2]
	Dimension menor_periodo[1000,2]
	Dimension rechazados_periodo[1000,2]
	Dimension especiales_periodo[1000,2]
	Dimension clasificacion_periodo[1000,2]
	
	total_op = 0
	total_general = 0
	validados_general = 0
	rechazados_general = 0
	especiales_general = 0
	registros_general = 0
	
	cont_excelente = 0
	cont_muy_bueno = 0
	cont_bueno = 0
	cont_regular = 0
	cont_deficiente = 0
	
	auxiliar = 1
	
	Repetir
		Segun auxiliar Hacer
			
			1:
				Si total_op = 0 Entonces
					Escribir "Ingrese cuantos operarios existen: "
				SiNo
					Escribir "Ingrese cuantos operarios adicionales desea ingresar: "
				FinSi
				
				Repetir
					Leer entrada
				Hasta Que entrada <> ""
				
				n_nuevos = ConvertirANumero(entrada)
				
				Mientras n_nuevos <= 0 O total_op + n_nuevos > 1000 Hacer
					Escribir "ERROR: Ingrese una cantidad mayor a cero."
					Escribir "No puede superar los 1000 operarios."
					Leer entrada
					n_nuevos = ConvertirANumero(entrada)
				FinMientras
				
				Para j = 1 Hasta n_nuevos Hacer
					
					total_op = total_op + 1
					total_1 = 0
					total_2 = 0
					rechazados = 0
					especiales = 0
					
					Escribir ""
					Escribir "========== OPERARIO ", total_op, " =========="
					
					Para periodo = 1 Hasta 2 Hacer
						
						total_procesado = 0
						mayor_val = 0
						menor_val = 0
						validados = 0
						rechazados_periodo[total_op,periodo] = 0
						especiales_periodo[total_op,periodo] = 0
						
						Escribir ""
						Escribir "========== PERIODO ", periodo, " =========="
						Escribir "Ingrese los 5 registros de produccion."
						Escribir "Rango permitido: 10 a 2000 unidades."
						
						Para i = 1 Hasta 5 Hacer
							
							Repetir
								Escribir "Ingrese la produccion del registro ", i, ": "
								Leer entrada
							Hasta Que entrada <> ""
							
							registro = ConvertirANumero(entrada)
							
							Mientras registro < 10 O registro > 2000 Hacer
								Escribir "ERROR: Valor fuera del rango permitido."
								rechazados_periodo[total_op,periodo] = rechazados_periodo[total_op,periodo] + 1
								
								Repetir
									Escribir "Ingrese nuevamente el registro ", i, ": "
									Leer entrada
								Hasta Que entrada <> ""
								
								registro = ConvertirANumero(entrada)
							FinMientras
							
							produccion[total_op,periodo,i] = registro
							validados = validados + 1
							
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
							
							Si registro = 2000 Entonces
								especiales_periodo[total_op,periodo] = especiales_periodo[total_op,periodo] + 1
							FinSi
							
						FinPara
						
						promedio = total_procesado / validados
						
						Si promedio >= 1600 Entonces
							clasificacion_final = "Produccion excelente"
						SiNo
							Si promedio >= 1200 Entonces
								clasificacion_final = "Produccion muy buena"
							SiNo
								Si promedio >= 800 Entonces
									clasificacion_final = "Produccion buena"
								SiNo
									Si promedio >= 400 Entonces
										clasificacion_final = "Produccion regular"
									SiNo
										clasificacion_final = "Produccion deficiente"
									FinSi
								FinSi
							FinSi
						FinSi
						
						total_periodo[total_op,periodo] = total_procesado
						promedio_periodo[total_op,periodo] = promedio
						mayor_periodo[total_op,periodo] = mayor_val
						menor_periodo[total_op,periodo] = menor_val
						clasificacion_periodo[total_op,periodo] = clasificacion_final
						
						rechazados = rechazados + rechazados_periodo[total_op,periodo]
						especiales = especiales + especiales_periodo[total_op,periodo]
						
						validados_general = validados_general + validados
						rechazados_general = rechazados_general + rechazados_periodo[total_op,periodo]
						especiales_general = especiales_general + especiales_periodo[total_op,periodo]
						total_general = total_general + total_procesado
						registros_general = registros_general + validados
						
						Si periodo = 1 Entonces
							total_1 = total_procesado
							promedio_1 = promedio
							clasificacion_1 = clasificacion_final
						SiNo
							total_2 = total_procesado
							promedio_2 = promedio
							clasificacion_2 = clasificacion_final
						FinSi
						
						Escribir ""
						Escribir "-------- RESUMEN DEL PERIODO ", periodo, " --------"
						Escribir "TOTAL PROCESADO: ", total_procesado
						Escribir "REGISTROS VALIDOS: ", validados
						Escribir "REGISTROS RECHAZADOS: ", rechazados_periodo[total_op,periodo]
						Escribir "REGISTROS ESPECIALES: ", especiales_periodo[total_op,periodo]
						Escribir "PROMEDIO: ", promedio
						Escribir "MAYOR PRODUCCION: ", mayor_val
						Escribir "MENOR PRODUCCION: ", menor_val
						Escribir "CLASIFICACION: ", clasificacion_final
						
					FinPara
					
					promedio_final = (promedio_1 + promedio_2) / 2
					diferencia = total_2 - total_1
					
					Si promedio_2 > promedio_1 Entonces
						comparacion = "La produccion aumento"
					SiNo
						Si promedio_2 < promedio_1 Entonces
							comparacion = "La produccion disminuyo"
						SiNo
							comparacion = "La produccion se mantuvo"
						FinSi
					FinSi
					
					Si promedio_final >= 1600 Entonces
						clasificacion_final = "Produccion excelente"
						cont_excelente = cont_excelente + 1
					SiNo
						Si promedio_final >= 1200 Entonces
							clasificacion_final = "Produccion muy buena"
							cont_muy_bueno = cont_muy_bueno + 1
						SiNo
							Si promedio_final >= 800 Entonces
								clasificacion_final = "Produccion buena"
								cont_bueno = cont_bueno + 1
							SiNo
								Si promedio_final >= 400 Entonces
									clasificacion_final = "Produccion regular"
									cont_regular = cont_regular + 1
								SiNo
									clasificacion_final = "Produccion deficiente"
									cont_deficiente = cont_deficiente + 1
								FinSi
							FinSi
						FinSi
					FinSi
					
					Escribir ""
					Escribir "========== COMPARACION DE PERIODOS =========="
					Escribir "TOTAL PERIODO 1: ", total_1
					Escribir "TOTAL PERIODO 2: ", total_2
					Escribir "DIFERENCIA: ", diferencia
					Escribir "COMPARACION: ", comparacion
					
					Escribir ""
					Escribir "========== RESUMEN DEL OPERARIO ", total_op, " =========="
					Escribir "TOTAL PRODUCIDO: ", total_1 + total_2
					Escribir "PROMEDIO PERIODO 1: ", promedio_1
					Escribir "PROMEDIO PERIODO 2: ", promedio_2
					Escribir "PROMEDIO GENERAL: ", promedio_final
					Escribir "REGISTROS RECHAZADOS: ", rechazados
					Escribir "REGISTROS ESPECIALES: ", especiales
					Escribir "CLASIFICACION PERIODO 1: ", clasificacion_1
					Escribir "CLASIFICACION PERIODO 2: ", clasificacion_2
					Escribir "CLASIFICACION FINAL: ", clasificacion_final
					Escribir "COMPARACION: ", comparacion
					
				FinPara
				
			2:
				Si total_op = 0 Entonces
					Escribir "No existen operarios registrados."
				SiNo
					
					Escribir ""
					Escribir "========== INFORME GENERAL =========="
					
					Para i = 1 Hasta total_op Hacer
						
						Escribir ""
						Escribir "-------- OPERARIO ", i, " --------"
						
						Para periodo = 1 Hasta 2 Hacer
							
							Escribir "PERIODO: ", periodo
							
							Para j = 1 Hasta 5 Hacer
								Escribir "REGISTRO ", j, ": ", produccion[i,periodo,j]
							FinPara
							
							Escribir "TOTAL: ", total_periodo[i,periodo]
							Escribir "PROMEDIO: ", promedio_periodo[i,periodo]
							Escribir "MAYOR PRODUCCION: ", mayor_periodo[i,periodo]
							Escribir "MENOR PRODUCCION: ", menor_periodo[i,periodo]
							Escribir "RECHAZADOS: ", rechazados_periodo[i,periodo]
							Escribir "ESPECIALES: ", especiales_periodo[i,periodo]
							Escribir "CLASIFICACION: ", clasificacion_periodo[i,periodo]
							
						FinPara
						
						Escribir "TOTAL DEL OPERARIO: ", total_periodo[i,1] + total_periodo[i,2]
						
						Si promedio_periodo[i,2] > promedio_periodo[i,1] Entonces
							Escribir "COMPARACION: Aumento de produccion"
						SiNo
							Si promedio_periodo[i,2] < promedio_periodo[i,1] Entonces
								Escribir "COMPARACION: Disminucion de produccion"
							SiNo
								Escribir "COMPARACION: Produccion igual"
							FinSi
						FinSi
						
					FinPara
					
					mayor_general = mayor_periodo[1,1]
					menor_general = menor_periodo[1,1]
					mayor_total = total_periodo[1,1] + total_periodo[1,2]
					menor_total = mayor_total
					op_mayor = 1
					op_menor = 1
					mayor_promedio = (promedio_periodo[1,1] + promedio_periodo[1,2]) / 2
					menor_promedio = mayor_promedio
					
					Para i = 1 Hasta total_op Hacer
						
						Para periodo = 1 Hasta 2 Hacer
							
							Si mayor_periodo[i,periodo] > mayor_general Entonces
								mayor_general = mayor_periodo[i,periodo]
							FinSi
							
							Si menor_periodo[i,periodo] < menor_general Entonces
								menor_general = menor_periodo[i,periodo]
							FinSi
							
						FinPara
						
						auxiliar = total_periodo[i,1] + total_periodo[i,2]
						
						Si auxiliar > mayor_total Entonces
							mayor_total = auxiliar
							op_mayor = i
						FinSi
						
						Si auxiliar < menor_total Entonces
							menor_total = auxiliar
							op_menor = i
						FinSi
						
						promedio_final = (promedio_periodo[i,1] + promedio_periodo[i,2]) / 2
						
						Si promedio_final > mayor_promedio Entonces
							mayor_promedio = promedio_final
						FinSi
						
						Si promedio_final < menor_promedio Entonces
							menor_promedio = promedio_final
						FinSi
						
					FinPara
					
					promedio_general = total_general / validados_general
					
					porc_especiales = (especiales_general * 100) / validados_general
					porc_rechazados = (rechazados_general * 100) / (validados_general + rechazados_general)
					
					Escribir ""
					Escribir "========== ESTADISTICAS GENERALES =========="
					Escribir "TOTAL DE OPERARIOS: ", total_op
					Escribir "TOTAL GENERAL PRODUCIDO: ", total_general
					Escribir "PROMEDIO GENERAL: ", promedio_general
					Escribir "REGISTROS VALIDOS: ", validados_general
					Escribir "REGISTROS RECHAZADOS: ", rechazados_general
					Escribir "REGISTROS ESPECIALES: ", especiales_general
					
					Escribir ""
					Escribir "========== VALORES EXTREMOS =========="
					Escribir "MAYOR PRODUCCION: ", mayor_general
					Escribir "MENOR PRODUCCION: ", menor_general
					
					Escribir ""
					Escribir "========== PORCENTAJES =========="
					Escribir "PORCENTAJE DE ESPECIALES: ", porc_especiales, "%"
					Escribir "PORCENTAJE DE RECHAZADOS: ", porc_rechazados, "%"
					
					Escribir ""
					Escribir "========== CLASIFICACIONES =========="
					Escribir "PRODUCCION EXCELENTE: ", cont_excelente
					Escribir "PRODUCCION MUY BUENA: ", cont_muy_bueno
					Escribir "PRODUCCION BUENA: ", cont_bueno
					Escribir "PRODUCCION REGULAR: ", cont_regular
					Escribir "PRODUCCION DEFICIENTE: ", cont_deficiente
					
					Escribir ""
					Escribir "========== COMPARACION DE OPERARIOS =========="
					Escribir "MAYOR PRODUCCION: OPERARIO ", op_mayor
					Escribir "TOTAL: ", mayor_total
					Escribir "MENOR PRODUCCION: OPERARIO ", op_menor
					Escribir "TOTAL: ", menor_total
					
					Escribir ""
					Escribir "========== COMPARACION DE PROMEDIOS =========="
					Escribir "MAYOR PROMEDIO: ", mayor_promedio
					Escribir "MENOR PROMEDIO: ", menor_promedio
					
				FinSi
				
			3:
				Escribir "Operacion finalizada."
				
			De Otro Modo:
				Escribir "ERROR: Opcion no valida."
				
		FinSegun
		
		Si auxiliar <> 3 Entonces
			Escribir ""
			Escribir "========== MENU PRINCIPAL =========="
			Escribir "1) Ingresar mas operarios"
			Escribir "2) Consultar resultados"
			Escribir "3) Salir"
			Escribir "Seleccione una opcion: "
			Leer auxiliar
		FinSi
		
	Hasta Que auxiliar = 3
	
	Escribir "Fin de la operacion."
	
FinAlgoritmo
