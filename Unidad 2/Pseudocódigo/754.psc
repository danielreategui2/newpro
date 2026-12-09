
Algoritmo Ej304_sistema_bancario
	
	Definir n_nuevos, total_clientes, i, j, periodo, registro Como Entero
	Definir cantidad_registros_validados, cantidad_registros_rechazados Como Entero
	Definir rechazados_cliente, especiales_cliente Como Entero
	Definir total_especiales, contador_registros_general Como Entero
	
	Definir mayor_val, menor_val Como Real
	Definir total_procesado, total_cliente Como Real
	Definir total_general, total_validos, total_rechazados Como Real
	Definir especiales_general Como Entero
	
	Definir mayor_general, menor_general Como Real
	Definir cliente_max_reg, cliente_min_reg Como Entero
	Definir periodo_max_reg, periodo_min_reg Como Entero
	
	Definir mayor_total, menor_total, cliente_mayor, cliente_menor Como Real
	Definir mayor_promedio, menor_promedio Como Real
	Definir cliente_prom_mayor, cliente_prom_menor Como Entero
	
	Definir total_periodo1, total_periodo2 Como Real
	Definir promedio_periodo1, promedio_periodo2 Como Real
	Definir diferencia, promedio, promedio_final Como Real
	Definir promedio_general, porcentaje_especiales, porcentaje_rechazados Como Real
	
	Definir cont_muy_alto, cont_alto, cont_medio Como Entero
	Definir cont_bajo, cont_muy_bajo Como Entero
	
	Definir auxiliar Como Entero
	Definir total_arr, rechazados_arr, especiales_arr Como Real
	Definir promedio_1_arr, promedio_2_arr, promedio_arr Como Real
	Definir mayor_arr, menor_arr Como Real
	Definir mayor_1_arr, menor_1_arr, mayor_2_arr, menor_2_arr Como Real
	
	Definir total_periodo_arr Como Real
	Definir promedio_periodo_arr Como Real
	Definir rechazados_periodo_arr, especiales_periodo_arr Como Entero
	
	Definir clasificacion_1_arr, clasificacion_2_arr Como Cadena
	Definir clasificacion_arr, comparacion_arr Como Cadena
	
	Definir clasificacion_final, clasificacion_texto Como Cadena
	Definir comparacion, entrada Como Cadena
	
	Definir saldos Como Real
	Definir clasificaciones Como Entero
	
	Dimension saldos[1000,2,5]
	
	Dimension total_arr[1000]
	Dimension rechazados_arr[1000]
	Dimension especiales_arr[1000]
	
	Dimension promedio_1_arr[1000]
	Dimension promedio_2_arr[1000]
	Dimension promedio_arr[1000]
	
	Dimension mayor_arr[1000]
	Dimension menor_arr[1000]
	
	Dimension mayor_1_arr[1000]
	Dimension menor_1_arr[1000]
	Dimension mayor_2_arr[1000]
	Dimension menor_2_arr[1000]
	
	Dimension total_periodo_arr[1000,2]
	Dimension promedio_periodo_arr[1000,2]
	Dimension rechazados_periodo_arr[1000,2]
	Dimension especiales_periodo_arr[1000,2]
	
	Dimension clasificacion_1_arr[1000]
	Dimension clasificacion_2_arr[1000]
	Dimension clasificacion_arr[1000]
	Dimension comparacion_arr[1000]
	
	Dimension clasificaciones[5]
	
	total_clientes = 0
	total_general = 0
	total_validos = 0
	total_rechazados = 0
	especiales_general = 0
	
	cont_muy_alto = 0
	cont_alto = 0
	cont_medio = 0
	cont_bajo = 0
	cont_muy_bajo = 0
	
	total_periodo1 = 0
	total_periodo2 = 0
	
	contador_registros_general = 0
	
	auxiliar = 1
	
	Para i = 1 Hasta 5 Hacer
		clasificaciones[i] = 0
	FinPara
	
	Repetir
		
		Segun auxiliar Hacer
			
			1:
				
				Si total_clientes = 0 Entonces
					Escribir "Ingrese cuantos clientes existen: "
				SiNo
					Escribir "Ingrese cuantos clientes adicionales desea ingresar: "
				FinSi
				
				Repetir
					Leer entrada
				Hasta Que entrada <> ""
				
				n_nuevos = ConvertirANumero(entrada)
				
				Mientras n_nuevos <= 0 O total_clientes + n_nuevos > 1000 Hacer
					Escribir "ERROR: Ingrese una cantidad mayor a cero."
					Escribir "No puede superar los 1000 clientes."
					Leer entrada
					n_nuevos = ConvertirANumero(entrada)
				FinMientras
				
				Para j = 1 Hasta n_nuevos Hacer
					
					total_clientes = total_clientes + 1
					
					total_cliente = 0
					rechazados_cliente = 0
					especiales_cliente = 0
					
					Escribir ""
					Escribir "========== CLIENTE ", total_clientes, " =========="
					
					Para periodo = 1 Hasta 2 Hacer
						
						total_procesado = 0
						mayor_val = 0
						menor_val = 0
						cantidad_registros_validados = 0
						cantidad_registros_rechazados = 0
						total_especiales = 0
						
						Escribir ""
						Escribir "========== PERIODO ", periodo, " =========="
						Escribir "Ingrese los 5 registros de saldo."
						Escribir "El rango permitido es de 0 a 10000 dolares."
						
						Para i = 1 Hasta 5 Hacer
							
							Repetir
								Escribir "Ingrese el saldo del registro ", i, ": "
								Leer entrada
							Hasta Que entrada <> ""
							
							registro = ConvertirANumero(entrada)
							
							Mientras registro < 0 O registro > 10000 Hacer
								
								Escribir "ERROR: Saldo fuera del rango permitido."
								cantidad_registros_rechazados = cantidad_registros_rechazados + 1
								
								Repetir
									Escribir "Ingrese nuevamente el saldo del registro ", i, ": "
									Leer entrada
								Hasta Que entrada <> ""
								
								registro = ConvertirANumero(entrada)
								
							FinMientras
							
							saldos[total_clientes,periodo,i] = registro
							
							cantidad_registros_validados = cantidad_registros_validados + 1
							
							Si cantidad_registros_validados = 1 Entonces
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
							
							Si registro = 10000 Entonces
								total_especiales = total_especiales + 1
							FinSi
							
							total_validos = total_validos + 1
							contador_registros_general = contador_registros_general + 1
							
							total_general = total_general + registro
							
							Si contador_registros_general = 1 Entonces
								mayor_general = registro
								menor_general = registro
								cliente_max_reg = total_clientes
								cliente_min_reg = total_clientes
								periodo_max_reg = periodo
								periodo_min_reg = periodo
							SiNo
								Si registro > mayor_general Entonces
									mayor_general = registro
									cliente_max_reg = total_clientes
									periodo_max_reg = periodo
								FinSi
								
								Si registro < menor_general Entonces
									menor_general = registro
									cliente_min_reg = total_clientes
									periodo_min_reg = periodo
								FinSi
							FinSi
							
						FinPara
						
						promedio = total_procesado / cantidad_registros_validados
						
						Si promedio >= 8000 Entonces
							clasificacion_final = "Saldo muy alto"
						SiNo
							Si promedio >= 6000 Entonces
								clasificacion_final = "Saldo alto"
							SiNo
								Si promedio >= 4000 Entonces
									clasificacion_final = "Saldo medio"
								SiNo
									Si promedio >= 2000 Entonces
										clasificacion_final = "Saldo bajo"
									SiNo
										clasificacion_final = "Saldo muy bajo"
									FinSi
								FinSi
							FinSi
						FinSi
						
						total_periodo_arr[total_clientes,periodo] = total_procesado
						promedio_periodo_arr[total_clientes,periodo] = promedio
						rechazados_periodo_arr[total_clientes,periodo] = cantidad_registros_rechazados
						especiales_periodo_arr[total_clientes,periodo] = total_especiales
						
						Si periodo = 1 Entonces
							total_periodo1 = total_periodo1 + total_procesado
							promedio_1_arr[total_clientes] = promedio
							mayor_1_arr[total_clientes] = mayor_val
							menor_1_arr[total_clientes] = menor_val
							clasificacion_1_arr[total_clientes] = clasificacion_final
						SiNo
							total_periodo2 = total_periodo2 + total_procesado
							promedio_2_arr[total_clientes] = promedio
							mayor_2_arr[total_clientes] = mayor_val
							menor_2_arr[total_clientes] = menor_val
							clasificacion_2_arr[total_clientes] = clasificacion_final
						FinSi
						
						total_cliente = total_cliente + total_procesado
						rechazados_cliente = rechazados_cliente + cantidad_registros_rechazados
						especiales_cliente = especiales_cliente + total_especiales
						
						total_rechazados = total_rechazados + cantidad_registros_rechazados
						especiales_general = especiales_general + total_especiales
						
						Escribir ""
						Escribir "-------- RESUMEN DEL PERIODO ", periodo, " --------"
						Escribir "CLIENTE: ", total_clientes
						
						Para i = 1 Hasta 5 Hacer
							Escribir "SALDO REGISTRO ", i, ": $", saldos[total_clientes,periodo,i]
						FinPara
						
						Escribir "TOTAL PROCESADO: $", total_procesado
						Escribir "REGISTROS VALIDOS: ", cantidad_registros_validados
						Escribir "REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
						Escribir "REGISTROS ESPECIALES: ", total_especiales
						Escribir "PROMEDIO: $", promedio
						Escribir "MAYOR SALDO: $", mayor_val
						Escribir "MENOR SALDO: $", menor_val
						Escribir "CLASIFICACION: ", clasificacion_final
						
					FinPara
					
					diferencia = promedio_2_arr[total_clientes] - promedio_1_arr[total_clientes]
					
					Si diferencia > 0 Entonces
						comparacion = "Aumento de saldo"
					SiNo
						Si diferencia < 0 Entonces
							comparacion = "Disminucion de saldo"
						SiNo
							comparacion = "Saldo sin cambios"
						FinSi
					FinSi
					
					promedio_final = (promedio_1_arr[total_clientes] + promedio_2_arr[total_clientes]) / 2
					
					Si promedio_final >= 8000 Entonces
						clasificacion_final = "Saldo muy alto"
						cont_muy_alto = cont_muy_alto + 1
						clasificaciones[1] = clasificaciones[1] + 1
					SiNo
						Si promedio_final >= 6000 Entonces
							clasificacion_final = "Saldo alto"
							cont_alto = cont_alto + 1
							clasificaciones[2] = clasificaciones[2] + 1
						SiNo
							Si promedio_final >= 4000 Entonces
								clasificacion_final = "Saldo medio"
								cont_medio = cont_medio + 1
								clasificaciones[3] = clasificaciones[3] + 1
							SiNo
								Si promedio_final >= 2000 Entonces
									clasificacion_final = "Saldo bajo"
									cont_bajo = cont_bajo + 1
									clasificaciones[4] = clasificaciones[4] + 1
								SiNo
									clasificacion_final = "Saldo muy bajo"
									cont_muy_bajo = cont_muy_bajo + 1
									clasificaciones[5] = clasificaciones[5] + 1
								FinSi
							FinSi
						FinSi
					FinSi
					
					total_arr[total_clientes] = total_cliente
					rechazados_arr[total_clientes] = rechazados_cliente
					especiales_arr[total_clientes] = especiales_cliente
					promedio_arr[total_clientes] = promedio_final
					clasificacion_arr[total_clientes] = clasificacion_final
					comparacion_arr[total_clientes] = comparacion
					
					mayor_arr[total_clientes] = mayor_1_arr[total_clientes]
					menor_arr[total_clientes] = menor_1_arr[total_clientes]
					
					Si mayor_2_arr[total_clientes] > mayor_arr[total_clientes] Entonces
						mayor_arr[total_clientes] = mayor_2_arr[total_clientes]
					FinSi
					
					Si menor_2_arr[total_clientes] < menor_arr[total_clientes] Entonces
						menor_arr[total_clientes] = menor_2_arr[total_clientes]
					FinSi
					
					Escribir ""
					Escribir "========== RESUMEN DEL CLIENTE ", total_clientes, " =========="
					Escribir "TOTAL DE SALDOS: $", total_cliente
					Escribir "PROMEDIO PERIODO 1: $", promedio_1_arr[total_clientes]
					Escribir "PROMEDIO PERIODO 2: $", promedio_2_arr[total_clientes]
					Escribir "PROMEDIO FINAL: $", promedio_final
					Escribir "REGISTROS RECHAZADOS: ", rechazados_cliente
					Escribir "REGISTROS ESPECIALES: ", especiales_cliente
					Escribir "MAYOR SALDO: $", mayor_arr[total_clientes]
					Escribir "MENOR SALDO: $", menor_arr[total_clientes]
					Escribir "CLASIFICACION PERIODO 1: ", clasificacion_1_arr[total_clientes]
					Escribir "CLASIFICACION PERIODO 2: ", clasificacion_2_arr[total_clientes]
					Escribir "CLASIFICACION FINAL: ", clasificacion_arr[total_clientes]
					Escribir "COMPARACION: ", comparacion
					Escribir "DIFERENCIA ENTRE PROMEDIOS: $", diferencia
					
				FinPara
				
			2:
				
				Si total_clientes = 0 Entonces
					Escribir "No existen clientes registrados."
				SiNo
					
					Escribir ""
					Escribir "========== RESUMEN DE TODOS LOS CLIENTES =========="
					
					Para j = 1 Hasta total_clientes Hacer
						
						Escribir ""
						Escribir "-------- CLIENTE ", j, " --------"
						
						Para periodo = 1 Hasta 2 Hacer
							
							Escribir "PERIODO: ", periodo
							
							Para i = 1 Hasta 5 Hacer
								Escribir "SALDO REGISTRO ", i, ": $", saldos[j,periodo,i]
							FinPara
							
							Escribir "TOTAL: $", total_periodo_arr[j,periodo]
							Escribir "PROMEDIO: $", promedio_periodo_arr[j,periodo]
							Escribir "REGISTROS RECHAZADOS: ", rechazados_periodo_arr[j,periodo]
							Escribir "REGISTROS ESPECIALES: ", especiales_periodo_arr[j,periodo]
							
							Si periodo = 1 Entonces
								Escribir "MAYOR SALDO: $", mayor_1_arr[j]
								Escribir "MENOR SALDO: $", menor_1_arr[j]
								Escribir "CLASIFICACION: ", clasificacion_1_arr[j]
							SiNo
								Escribir "MAYOR SALDO: $", mayor_2_arr[j]
								Escribir "MENOR SALDO: $", menor_2_arr[j]
								Escribir "CLASIFICACION: ", clasificacion_2_arr[j]
							FinSi
							
						FinPara
						
						Escribir "TOTAL DEL CLIENTE: $", total_arr[j]
						Escribir "PROMEDIO FINAL: $", promedio_arr[j]
						Escribir "REGISTROS RECHAZADOS: ", rechazados_arr[j]
						Escribir "REGISTROS ESPECIALES: ", especiales_arr[j]
						Escribir "MAYOR SALDO: $", mayor_arr[j]
						Escribir "MENOR SALDO: $", menor_arr[j]
						Escribir "CLASIFICACION FINAL: ", clasificacion_arr[j]
						Escribir "COMPARACION: ", comparacion_arr[j]
						
						diferencia = promedio_2_arr[j] - promedio_1_arr[j]
						Escribir "DIFERENCIA ENTRE PERIODOS: $", diferencia
						
					FinPara
					
					mayor_total = total_arr[1]
					menor_total = total_arr[1]
					cliente_mayor = 1
					cliente_menor = 1
					
					mayor_promedio = promedio_arr[1]
					menor_promedio = promedio_arr[1]
					cliente_prom_mayor = 1
					cliente_prom_menor = 1
					
					Para i = 2 Hasta total_clientes Hacer
						
						Si total_arr[i] > mayor_total Entonces
							mayor_total = total_arr[i]
							cliente_mayor = i
						FinSi
						
						Si total_arr[i] < menor_total Entonces
							menor_total = total_arr[i]
							cliente_menor = i
						FinSi
						
						Si promedio_arr[i] > mayor_promedio Entonces
							mayor_promedio = promedio_arr[i]
							cliente_prom_mayor = i
						FinSi
						
						Si promedio_arr[i] < menor_promedio Entonces
							menor_promedio = promedio_arr[i]
							cliente_prom_menor = i
						FinSi
						
					FinPara
					
					promedio_general = total_general / total_validos
					
					porcentaje_especiales = (especiales_general * 100) / total_validos
					
					Si (total_validos + total_rechazados) > 0 Entonces
						porcentaje_rechazados = (total_rechazados * 100) / (total_validos + total_rechazados)
					SiNo
						porcentaje_rechazados = 0
					FinSi
					
					promedio_periodo1 = total_periodo1 / (total_clientes * 5)
					promedio_periodo2 = total_periodo2 / (total_clientes * 5)
					
					Escribir ""
					Escribir "========== ESTADISTICAS GENERALES =========="
					Escribir "TOTAL DE CLIENTES: ", total_clientes
					Escribir "TOTAL GENERAL DE SALDOS: $", total_general
					Escribir "TOTAL DE REGISTROS VALIDOS: ", total_validos
					Escribir "TOTAL DE REGISTROS RECHAZADOS: ", total_rechazados
					Escribir "TOTAL DE REGISTROS ESPECIALES: ", especiales_general
					Escribir "PROMEDIO GENERAL: $", promedio_general
					
					Escribir ""
					Escribir "========== VALORES EXTREMOS =========="
					Escribir "MAYOR SALDO GENERAL: $", mayor_general
					Escribir "PERTENECE AL CLIENTE: ", cliente_max_reg
					Escribir "PERIODO: ", periodo_max_reg
					Escribir "MENOR SALDO GENERAL: $", menor_general
					Escribir "PERTENECE AL CLIENTE: ", cliente_min_reg
					Escribir "PERIODO: ", periodo_min_reg
					
					Escribir ""
					Escribir "========== PORCENTAJES =========="
					Escribir "PORCENTAJE DE REGISTROS ESPECIALES: ", porcentaje_especiales, "%"
					Escribir "PORCENTAJE DE REGISTROS RECHAZADOS: ", porcentaje_rechazados, "%"
					
					Escribir ""
					Escribir "========== CLASIFICACIONES GENERALES =========="
					Escribir "SALDO MUY ALTO: ", cont_muy_alto
					Escribir "SALDO ALTO: ", cont_alto
					Escribir "SALDO MEDIO: ", cont_medio
					Escribir "SALDO BAJO: ", cont_bajo
					Escribir "SALDO MUY BAJO: ", cont_muy_bajo
					
					Escribir ""
					Escribir "========== COMPARACION ENTRE CLIENTES =========="
					Escribir "CLIENTE CON MAYOR TOTAL: ", cliente_mayor
					Escribir "TOTAL: $", mayor_total
					Escribir "CLIENTE CON MENOR TOTAL: ", cliente_menor
					Escribir "TOTAL: $", menor_total
					
					Escribir ""
					Escribir "========== COMPARACION DE PROMEDIOS =========="
					Escribir "CLIENTE CON MAYOR PROMEDIO: ", cliente_prom_mayor
					Escribir "PROMEDIO: $", mayor_promedio
					Escribir "CLIENTE CON MENOR PROMEDIO: ", cliente_prom_menor
					Escribir "PROMEDIO: $", menor_promedio
					
					Escribir ""
					Escribir "========== COMPARACION ENTRE PERIODOS =========="
					Escribir "TOTAL PERIODO 1: $", total_periodo1
					Escribir "PROMEDIO PERIODO 1: $", promedio_periodo1
					Escribir "TOTAL PERIODO 2: $", total_periodo2
					Escribir "PROMEDIO PERIODO 2: $", promedio_periodo2
					
					diferencia = promedio_periodo2 - promedio_periodo1
					
					Escribir "DIFERENCIA GENERAL: $", diferencia
					
					Si diferencia > 0 Entonces
						Escribir "RESULTADO: Los saldos aumentaron."
					SiNo
						Si diferencia < 0 Entonces
							Escribir "RESULTADO: Los saldos disminuyeron."
						SiNo
							Escribir "RESULTADO: Los saldos se mantuvieron."
						FinSi
					FinSi
					
				FinSi
				
			3:
				Escribir "Operacion finalizada."
				
			De Otro Modo:
				Escribir "ERROR: Opcion no valida."
				
		FinSegun
		
		Si auxiliar <> 3 Entonces
			Escribir ""
			Escribir "========== MENU PRINCIPAL =========="
			Escribir "1) Ingresar mas clientes"
			Escribir "2) Mostrar resultados y estadisticas"
			Escribir "3) Salir"
			Escribir "Seleccione una opcion: "
			Leer auxiliar
		FinSi
		
	Hasta Que auxiliar = 3
	
	Escribir "Fin de la operacion."
	
FinAlgoritmo
