
Algoritmo Ej756_sistema_transporte
	
	Definir n_nuevos, total_cond, i, j, periodo, registro Como Entero
	Definir total_procesado, validados, rechazados Como Entero
	Definir mayor_val, menor_val, especiales Como Entero
	Definir rechazados_cond, especiales_cond Como Entero
	Definir validados_general, rechazados_general, especiales_general Como Entero
	Definir total_general, total_1, total_2 Como Entero
	Definir total_cond_arr, rechazados_arr, especiales_arr Como Entero
	Definir mayor_arr, menor_arr Como Entero
	Definir mayor_periodo, menor_periodo Como Entero
	Definir total_periodo Como Entero
	Definir rechazados_periodo, especiales_periodo Como Entero
	Definir clasificaciones Como Entero
	Definir cont_muy_alta, cont_alta, cont_moderada Como Entero
	Definir cont_baja, cont_muy_baja Como Entero
	
	Definir mayor_general, menor_general Como Entero
	Definir cond_mayor, cond_menor Como Entero
	Definir mayor_total, menor_total Como Entero
	Definir cond_total_mayor, cond_total_menor Como Entero
	Definir mayor_prom, menor_prom Como Real
	Definir cond_prom_mayor, cond_prom_menor Como Entero
	
	Definir promedio, promedio_general, promedio_1, promedio_2 Como Real
	Definir promedio_final, diferencia Como Real
	Definir porc_especiales, porc_rechazados Como Real
	
	Definir clasificacion, clasificacion_final Como Cadena
	Definir comparacion, entrada Como Cadena
	Definir opcion_ Como Entero
	
	Definir distancia Como Entero
	
	Dimension distancia[1000,2,5]
	Dimension total_periodo[1000,2]
	Dimension mayor_periodo[1000,2]
	Dimension menor_periodo[1000,2]
	Dimension rechazados_periodo[1000,2]
	Dimension especiales_periodo[1000,2]
	Dimension clasificaciones[1000,2]
	
	Dimension total_cond_arr[1000]
	Dimension rechazados_arr[1000]
	Dimension especiales_arr[1000]
	Dimension mayor_arr[1000]
	Dimension menor_arr[1000]
	
	total_cond = 0
	total_general = 0
	validados_general = 0
	rechazados_general = 0
	especiales_general = 0
	
	cont_muy_alta = 0
	cont_alta = 0
	cont_moderada = 0
	cont_baja = 0
	cont_muy_baja = 0
	
	opcion_ = 1
	
	Repetir
		
		Segun opcion_ Hacer
			
			1:
				
				Si total_cond = 0 Entonces
					Escribir "Ingrese cuantos conductores existen: "
				SiNo
					Escribir "Ingrese cuantos conductores adicionales desea ingresar: "
				FinSi
				
				Repetir
					Leer entrada
				Hasta Que entrada <> ""
				
				n_nuevos = ConvertirANumero(entrada)
				
				Mientras n_nuevos <= 0 O total_cond + n_nuevos > 1000 Hacer
					Escribir "ERROR: Ingrese una cantidad mayor a cero."
					Escribir "No puede superar los 1000 conductores."
					Leer entrada
					n_nuevos = ConvertirANumero(entrada)
				FinMientras
				
				Para j = 1 Hasta n_nuevos Hacer
					
					total_cond = total_cond + 1
					
					total_1 = 0
					total_2 = 0
					rechazados_cond = 0
					especiales_cond = 0
					
					Escribir ""
					Escribir "========== CONDUCTOR ", total_cond, " =========="
					
					Para periodo = 1 Hasta 2 Hacer
						
						total_procesado = 0
						mayor_val = 0
						menor_val = 0
						validados = 0
						rechazados = 0
						especiales = 0
						
						Escribir ""
						Escribir "========== PERIODO ", periodo, " =========="
						Escribir "Ingrese las 5 distancias recorridas."
						Escribir "Rango permitido: 1 a 500 kilometros."
						
						Para i = 1 Hasta 5 Hacer
							
							Repetir
								Escribir "Ingrese la distancia del registro ", i, ": "
								Leer entrada
							Hasta Que entrada <> ""
							
							registro = ConvertirANumero(entrada)
							
							Mientras registro < 1 O registro > 500 Hacer
								
								Escribir "ERROR: Distancia fuera del rango."
								rechazados = rechazados + 1
								
								Repetir
									Escribir "Ingrese nuevamente el registro ", i, ": "
									Leer entrada
								Hasta Que entrada <> ""
								
								registro = ConvertirANumero(entrada)
								
							FinMientras
							
							distancia[total_cond,periodo,i] = registro
							
							validados = validados + 1
							total_procesado = total_procesado + registro
							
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
							
							Si registro = 500 Entonces
								especiales = especiales + 1
							FinSi
							
						FinPara
						
						promedio = total_procesado / validados
						
						Si promedio >= 400 Entonces
							clasificacion = "Distancia muy alta"
							clasificaciones[total_cond,periodo] = 1
						SiNo
							Si promedio >= 300 Entonces
								clasificacion = "Distancia alta"
								clasificaciones[total_cond,periodo] = 2
							SiNo
								Si promedio >= 200 Entonces
									clasificacion = "Distancia moderada"
									clasificaciones[total_cond,periodo] = 3
								SiNo
									Si promedio >= 100 Entonces
										clasificacion = "Distancia baja"
										clasificaciones[total_cond,periodo] = 4
									SiNo
										clasificacion = "Distancia muy baja"
										clasificaciones[total_cond,periodo] = 5
									FinSi
								FinSi
							FinSi
						FinSi
						
						total_periodo[total_cond,periodo] = total_procesado
						mayor_periodo[total_cond,periodo] = mayor_val
						menor_periodo[total_cond,periodo] = menor_val
						rechazados_periodo[total_cond,periodo] = rechazados
						especiales_periodo[total_cond,periodo] = especiales
						
						Si periodo = 1 Entonces
							total_1 = total_procesado
							promedio_1 = promedio
						SiNo
							total_2 = total_procesado
							promedio_2 = promedio
						FinSi
						
						rechazados_cond = rechazados_cond + rechazados
						especiales_cond = especiales_cond + especiales
						
						total_general = total_general + total_procesado
						validados_general = validados_general + validados
						rechazados_general = rechazados_general + rechazados
						especiales_general = especiales_general + especiales
						
						Segun clasificaciones[total_cond,periodo] Hacer
							1:
								cont_muy_alta = cont_muy_alta + 1
							2:
								cont_alta = cont_alta + 1
							3:
								cont_moderada = cont_moderada + 1
							4:
								cont_baja = cont_baja + 1
							5:
								cont_muy_baja = cont_muy_baja + 1
						FinSegun
						
						Escribir ""
						Escribir "-------- RESUMEN DEL PERIODO ", periodo, " --------"
						
						Para i = 1 Hasta 5 Hacer
							Escribir "REGISTRO ", i, ": ", distancia[total_cond,periodo,i], " km"
						FinPara
						
						Escribir "TOTAL RECORRIDO: ", total_procesado, " km"
						Escribir "REGISTROS VALIDOS: ", validados
						Escribir "REGISTROS RECHAZADOS: ", rechazados
						Escribir "REGISTROS ESPECIALES: ", especiales
						Escribir "PROMEDIO: ", promedio, " km"
						Escribir "MAYOR DISTANCIA: ", mayor_val, " km"
						Escribir "MENOR DISTANCIA: ", menor_val, " km"
						Escribir "CLASIFICACION: ", clasificacion
						
					FinPara
					
					promedio_final = (promedio_1 + promedio_2) / 2
					diferencia = total_2 - total_1
					
					Si total_2 > total_1 Entonces
						comparacion = "Aumento la distancia recorrida"
					SiNo
						Si total_2 < total_1 Entonces
							comparacion = "Disminuyo la distancia recorrida"
						SiNo
							comparacion = "Mantuvo la misma distancia"
						FinSi
					FinSi
					
					Si promedio_final >= 400 Entonces
						clasificacion_final = "Distancia muy alta"
					SiNo
						Si promedio_final >= 300 Entonces
							clasificacion_final = "Distancia alta"
						SiNo
							Si promedio_final >= 200 Entonces
								clasificacion_final = "Distancia moderada"
							SiNo
								Si promedio_final >= 100 Entonces
									clasificacion_final = "Distancia baja"
								SiNo
									clasificacion_final = "Distancia muy baja"
								FinSi
							FinSi
						FinSi
					FinSi
					
					total_cond_arr[total_cond] = total_1 + total_2
					rechazados_arr[total_cond] = rechazados_cond
					especiales_arr[total_cond] = especiales_cond
					
					mayor_arr[total_cond] = mayor_periodo[total_cond,1]
					menor_arr[total_cond] = menor_periodo[total_cond,1]
					
					Si mayor_periodo[total_cond,2] > mayor_arr[total_cond] Entonces
						mayor_arr[total_cond] = mayor_periodo[total_cond,2]
					FinSi
					
					Si menor_periodo[total_cond,2] < menor_arr[total_cond] Entonces
						menor_arr[total_cond] = menor_periodo[total_cond,2]
					FinSi
					
					Escribir ""
					Escribir "========== COMPARACION DE PERIODOS =========="
					Escribir "TOTAL PERIODO 1: ", total_1, " km"
					Escribir "TOTAL PERIODO 2: ", total_2, " km"
					Escribir "DIFERENCIA: ", diferencia, " km"
					Escribir "COMPARACION: ", comparacion
					
					Escribir ""
					Escribir "========== RESUMEN DEL CONDUCTOR ", total_cond, " =========="
					Escribir "TOTAL RECORRIDO: ", total_cond_arr[total_cond], " km"
					Escribir "PROMEDIO GENERAL: ", promedio_final, " km"
					Escribir "REGISTROS RECHAZADOS: ", rechazados_cond
					Escribir "REGISTROS ESPECIALES: ", especiales_cond
					Escribir "MAYOR DISTANCIA: ", mayor_arr[total_cond], " km"
					Escribir "MENOR DISTANCIA: ", menor_arr[total_cond], " km"
					Escribir "CLASIFICACION FINAL: ", clasificacion_final
					
				FinPara
				
			2:
				
				Si total_cond = 0 Entonces
					Escribir "No existen conductores registrados."
				SiNo
					
					Escribir ""
					Escribir "========== INFORME GENERAL =========="
					
					Para i = 1 Hasta total_cond Hacer
						
						Escribir ""
						Escribir "========== CONDUCTOR ", i, " =========="
						
						Para periodo = 1 Hasta 2 Hacer
							
							Escribir ""
							Escribir "PERIODO: ", periodo
							
							Para j = 1 Hasta 5 Hacer
								Escribir "REGISTRO ", j, ": ", distancia[i,periodo,j], " km"
							FinPara
							
							Escribir "TOTAL: ", total_periodo[i,periodo], " km"
							Escribir "PROMEDIO: ", total_periodo[i,periodo] / 5
							Escribir "MAYOR DISTANCIA: ", mayor_periodo[i,periodo]
							Escribir "MENOR DISTANCIA: ", menor_periodo[i,periodo]
							Escribir "RECHAZADOS: ", rechazados_periodo[i,periodo]
							Escribir "ESPECIALES: ", especiales_periodo[i,periodo]
							
							Segun clasificaciones[i,periodo] Hacer
								1:
									clasificacion = "Distancia muy alta"
								2:
									clasificacion = "Distancia alta"
								3:
									clasificacion = "Distancia moderada"
								4:
									clasificacion = "Distancia baja"
								5:
									clasificacion = "Distancia muy baja"
							FinSegun
							
							Escribir "CLASIFICACION: ", clasificacion
							
						FinPara
						
						Escribir ""
						Escribir "TOTAL DEL CONDUCTOR: ", total_cond_arr[i]
						Escribir "PROMEDIO GENERAL: ", total_cond_arr[i] / 10
						Escribir "REGISTROS RECHAZADOS: ", rechazados_arr[i]
						Escribir "REGISTROS ESPECIALES: ", especiales_arr[i]
						Escribir "MAYOR DISTANCIA: ", mayor_arr[i]
						Escribir "MENOR DISTANCIA: ", menor_arr[i]
						
						Si total_periodo[i,2] > total_periodo[i,1] Entonces
							Escribir "COMPARACION: Aumento de distancia"
						SiNo
							Si total_periodo[i,2] < total_periodo[i,1] Entonces
								Escribir "COMPARACION: Disminucion de distancia"
							SiNo
								Escribir "COMPARACION: Distancias iguales"
							FinSi
						FinSi
						
					FinPara
					
					mayor_general = mayor_arr[1]
					menor_general = menor_arr[1]
					cond_mayor = 1
					cond_menor = 1
					
					mayor_total = total_cond_arr[1]
					menor_total = total_cond_arr[1]
					cond_total_mayor = 1
					cond_total_menor = 1
					
					mayor_prom = total_cond_arr[1] / 10
					menor_prom = total_cond_arr[1] / 10
					cond_prom_mayor = 1
					cond_prom_menor = 1
					
					Para i = 2 Hasta total_cond Hacer
						
						Si mayor_arr[i] > mayor_general Entonces
							mayor_general = mayor_arr[i]
							cond_mayor = i
						FinSi
						
						Si menor_arr[i] < menor_general Entonces
							menor_general = menor_arr[i]
							cond_menor = i
						FinSi
						
						Si total_cond_arr[i] > mayor_total Entonces
							mayor_total = total_cond_arr[i]
							cond_total_mayor = i
						FinSi
						
						Si total_cond_arr[i] < menor_total Entonces
							menor_total = total_cond_arr[i]
							cond_total_menor = i
						FinSi
						
						Si total_cond_arr[i] / 10 > mayor_prom Entonces
							mayor_prom = total_cond_arr[i] / 10
							cond_prom_mayor = i
						FinSi
						
						Si total_cond_arr[i] / 10 < menor_prom Entonces
							menor_prom = total_cond_arr[i] / 10
							cond_prom_menor = i
						FinSi
						
					FinPara
					
					promedio_general = total_general / validados_general
					porc_especiales = (especiales_general * 100) / validados_general
					porc_rechazados = (rechazados_general * 100) / (validados_general + rechazados_general)
					
					Escribir ""
					Escribir "========== ESTADISTICAS GENERALES =========="
					Escribir "TOTAL DE CONDUCTORES: ", total_cond
					Escribir "TOTAL GENERAL RECORRIDO: ", total_general, " km"
					Escribir "PROMEDIO GENERAL: ", promedio_general, " km"
					Escribir "REGISTROS VALIDOS: ", validados_general
					Escribir "REGISTROS RECHAZADOS: ", rechazados_general
					Escribir "REGISTROS ESPECIALES: ", especiales_general
					
					Escribir ""
					Escribir "========== VALORES EXTREMOS =========="
					Escribir "MAYOR DISTANCIA: ", mayor_general, " km"
					Escribir "PERTENECE AL CONDUCTOR: ", cond_mayor
					Escribir "MENOR DISTANCIA: ", menor_general, " km"
					Escribir "PERTENECE AL CONDUCTOR: ", cond_menor
					
					Escribir ""
					Escribir "========== PORCENTAJES =========="
					Escribir "PORCENTAJE DE ESPECIALES: ", porc_especiales, "%"
					Escribir "PORCENTAJE DE RECHAZADOS: ", porc_rechazados, "%"
					
					Escribir ""
					Escribir "========== CLASIFICACIONES =========="
					Escribir "DISTANCIA MUY ALTA: ", cont_muy_alta
					Escribir "DISTANCIA ALTA: ", cont_alta
					Escribir "DISTANCIA MODERADA: ", cont_moderada
					Escribir "DISTANCIA BAJA: ", cont_baja
					Escribir "DISTANCIA MUY BAJA: ", cont_muy_baja
					
					Escribir ""
					Escribir "========== COMPARACION DE TOTALES =========="
					Escribir "MAYOR TOTAL: CONDUCTOR ", cond_total_mayor
					Escribir "DISTANCIA: ", mayor_total, " km"
					Escribir "MENOR TOTAL: CONDUCTOR ", cond_total_menor
					Escribir "DISTANCIA: ", menor_total, " km"
					
					Escribir ""
					Escribir "========== COMPARACION DE PROMEDIOS =========="
					Escribir "MAYOR PROMEDIO: CONDUCTOR ", cond_prom_mayor
					Escribir "PROMEDIO: ", mayor_prom, " km"
					Escribir "MENOR PROMEDIO: CONDUCTOR ", cond_prom_menor
					Escribir "PROMEDIO: ", menor_prom, " km"
					
				FinSi
				
			3:
				Escribir "Operacion finalizada."
				
			De Otro Modo:
				Escribir "ERROR: Opcion no valida."
				
		FinSegun
		
		Si opcion_ <> 3 Entonces
			Escribir ""
			Escribir "========== MENU PRINCIPAL =========="
			Escribir "1) Ingresar mas conductores"
			Escribir "2) Mostrar informes y estadisticas"
			Escribir "3) Salir"
			Escribir "Seleccione una opcion: "
			Leer opcion_
		FinSi
		
	Hasta Que opcion_ = 3
	
	Escribir "Fin de la operacion."
	
FinAlgoritmo
