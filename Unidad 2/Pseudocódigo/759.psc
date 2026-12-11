
Algoritmo Ej309_sistema_hospitalario
	
	Definir n_nuevos, total_pac, i, j, p, r Como Entero
	Definir reg, total_reg, val, rech Como Entero
	Definir mayor, menor, esp Como Entero
	
	Definir rech_pac, esp_pac Como Entero
	Definir val_gen, rech_gen, esp_gen Como Entero
	Definir total_gen Como Entero
	
	Definir cont_crit, cont_alta, cont_mod Como Entero
	Definir cont_baja, cont_muy_baja Como Entero
	
	Definir pac_may, pac_men Como Entero
	Definir reg_may, reg_men Como Entero
	Definir cod_may, cod_men Como Entero
	
	Definir total_p1, total_p2 Como Entero
	Definir total_pac_ Como Entero
	
	Definir prom, prom_p1, prom_p2 Como Real
	Definir prom_final, prom_gen Como Real
	Definir prom_may, prom_men Como Real
	Definir porc_rech, porc_esp Como Real
	Definir dif Como Real
	
	Definir mayor_gen, menor_gen Como Entero
	
	Definir opc, entrada Como Cadena
	Definir clasif, clasif_p1, clasif_p2 Como Cadena
	Definir comp Como Cadena
	
	Definir total_arr, rech_arr, esp_arr Como Entero
	Definir mayor_arr, menor_arr Como Entero
	Definir total_p1_arr, total_p2_arr Como Entero
	Definir mayor_p1_arr, menor_p1_arr Como Entero
	Definir mayor_p2_arr, menor_p2_arr Como Entero
	
	Definir prom_p1_arr, prom_p2_arr, prom_arr Como Real
	Definir clasif_p1_arr, clasif_p2_arr Como Cadena
	Definir clasif_arr, comp_arr Como Cadena
	
	Definir total_per, mayor_per, menor_per Como Entero
	Definir rech_per, esp_per Como Entero
	Definir prom_per Como Real
	Definir clasif_per Como Cadena
	
	Dimension total_arr[1000]
	Dimension rech_arr[1000]
	Dimension esp_arr[1000]
	Dimension mayor_arr[1000]
	Dimension menor_arr[1000]
	
	Dimension total_p1_arr[1000]
	Dimension total_p2_arr[1000]
	Dimension mayor_p1_arr[1000]
	Dimension menor_p1_arr[1000]
	Dimension mayor_p2_arr[1000]
	Dimension menor_p2_arr[1000]
	
	Dimension prom_p1_arr[1000]
	Dimension prom_p2_arr[1000]
	Dimension prom_arr[1000]
	
	Dimension clasif_p1_arr[1000]
	Dimension clasif_p2_arr[1000]
	Dimension clasif_arr[1000]
	Dimension comp_arr[1000]
	
	Dimension total_per[1000,2]
	Dimension mayor_per[1000,2]
	Dimension menor_per[1000,2]
	Dimension rech_per[1000,2]
	Dimension esp_per[1000,2]
	Dimension prom_per[1000,2]
	Dimension clasif_per[1000,2]
	
	total_pac = 0
	total_gen = 0
	val_gen = 0
	rech_gen = 0
	esp_gen = 0
	
	cont_crit = 0
	cont_alta = 0
	cont_mod = 0
	cont_baja = 0
	cont_muy_baja = 0
	
	mayor_gen = 0
	menor_gen = 0
	
	opc = "1"
	
	Repetir
		
		Segun opc Hacer
			
			"1":
				
				Si total_pac = 0 Entonces
					Escribir "Ingrese cuantos pacientes existen: "
				SiNo
					Escribir "Ingrese cuantos pacientes adicionales desea ingresar: "
				FinSi
				
				Repetir
					Leer entrada
				Hasta Que entrada <> ""
				
				n_nuevos = ConvertirANumero(entrada)
				
				Mientras n_nuevos <= 0 O total_pac + n_nuevos > 1000 Hacer
					Escribir "ERROR: Ingrese una cantidad mayor a cero."
					Escribir "No puede superar los 1000 pacientes."
					Leer entrada
					n_nuevos = ConvertirANumero(entrada)
				FinMientras
				
				Para j = 1 Hasta n_nuevos Hacer
					
					total_pac = total_pac + 1
					
					total_p1 = 0
					total_p2 = 0
					rech_pac = 0
					esp_pac = 0
					
					Escribir ""
					Escribir "========== PACIENTE ", total_pac, " =========="
					
					Para p = 1 Hasta 2 Hacer
						
						total_reg = 0
						mayor = 0
						menor = 0
						val = 0
						rech = 0
						esp = 0
						
						Escribir ""
						Escribir "========== PERIODO ", p, " =========="
						Escribir "Ingrese los 5 niveles de prioridad."
						Escribir "Rango permitido: 1 a 100 puntos."
						
						Para i = 1 Hasta 5 Hacer
							
							Repetir
								Escribir "Ingrese la prioridad del registro ", i, ": "
								Leer entrada
							Hasta Que entrada <> ""
							
							reg = ConvertirANumero(entrada)
							
							Mientras reg < 1 O reg > 100 Hacer
								
								Escribir "ERROR: Valor fuera del rango."
								rech = rech + 1
								
								Repetir
									Escribir "Ingrese nuevamente el registro ", i, ": "
									Leer entrada
								Hasta Que entrada <> ""
								
								reg = ConvertirANumero(entrada)
								
							FinMientras
							
							val = val + 1
							
							Si i = 1 Entonces
								mayor = reg
								menor = reg
							SiNo
								Si reg > mayor Entonces
									mayor = reg
								FinSi
								
								Si reg < menor Entonces
									menor = reg
								FinSi
							FinSi
							
							total_reg = total_reg + reg
							
							Si reg = 100 Entonces
								esp = esp + 1
							FinSi
							
							Si total_pac = 1 Y p = 1 Y i = 1 Entonces
								mayor_gen = reg
								menor_gen = reg
							SiNo
								Si reg > mayor_gen Entonces
									mayor_gen = reg
								FinSi
								
								Si reg < menor_gen Entonces
									menor_gen = reg
								FinSi
							FinSi
							
						FinPara
						
						prom = total_reg / val
						
						Si prom >= 80 Entonces
							clasif = "Prioridad critica"
						SiNo
							Si prom >= 60 Entonces
								clasif = "Prioridad alta"
							SiNo
								Si prom >= 40 Entonces
									clasif = "Prioridad moderada"
								SiNo
									Si prom >= 20 Entonces
										clasif = "Prioridad baja"
									SiNo
										clasif = "Prioridad muy baja"
									FinSi
								FinSi
							FinSi
						FinSi
						
						total_per[total_pac,p] = total_reg
						mayor_per[total_pac,p] = mayor
						menor_per[total_pac,p] = menor
						rech_per[total_pac,p] = rech
						esp_per[total_pac,p] = esp
						prom_per[total_pac,p] = prom
						clasif_per[total_pac,p] = clasif
						
						Si p = 1 Entonces
							total_p1 = total_reg
							prom_p1 = prom
							clasif_p1 = clasif
							mayor_p1_arr[total_pac] = mayor
							menor_p1_arr[total_pac] = menor
						SiNo
							total_p2 = total_reg
							prom_p2 = prom
							clasif_p2 = clasif
							mayor_p2_arr[total_pac] = mayor
							menor_p2_arr[total_pac] = menor
						FinSi
						
						rech_pac = rech_pac + rech
						esp_pac = esp_pac + esp
						
						val_gen = val_gen + val
						rech_gen = rech_gen + rech
						esp_gen = esp_gen + esp
						total_gen = total_gen + total_reg
						
						Escribir ""
						Escribir "-------- INFORME PARCIAL --------"
						Escribir "PACIENTE: ", total_pac
						Escribir "PERIODO: ", p
						Escribir "TOTAL PROCESADO: ", total_reg
						Escribir "REGISTROS VALIDOS: ", val
						Escribir "REGISTROS RECHAZADOS: ", rech
						Escribir "REGISTROS ESPECIALES: ", esp
						Escribir "PROMEDIO: ", prom
						Escribir "MAYOR VALOR: ", mayor
						Escribir "MENOR VALOR: ", menor
						Escribir "CLASIFICACION: ", clasif
						
					FinPara
					
					prom_final = (prom_p1 + prom_p2) / 2
					
					Si prom_p2 > prom_p1 Entonces
						comp = "Aumento de prioridad"
					SiNo
						Si prom_p2 < prom_p1 Entonces
							comp = "Disminucion de prioridad"
						SiNo
							comp = "Se mantuvo la prioridad"
						FinSi
					FinSi
					
					Si prom_final >= 80 Entonces
						clasif = "Prioridad critica"
						cont_crit = cont_crit + 1
					SiNo
						Si prom_final >= 60 Entonces
							clasif = "Prioridad alta"
							cont_alta = cont_alta + 1
						SiNo
							Si prom_final >= 40 Entonces
								clasif = "Prioridad moderada"
								cont_mod = cont_mod + 1
							SiNo
								Si prom_final >= 20 Entonces
									clasif = "Prioridad baja"
									cont_baja = cont_baja + 1
								SiNo
									clasif = "Prioridad muy baja"
									cont_muy_baja = cont_muy_baja + 1
								FinSi
							FinSi
						FinSi
					FinSi
					
					total_pac_ = total_p1 + total_p2
					
					total_arr[total_pac] = total_pac_
					total_p1_arr[total_pac] = total_p1
					total_p2_arr[total_pac] = total_p2
					
					rech_arr[total_pac] = rech_pac
					esp_arr[total_pac] = esp_pac
					
					mayor_arr[total_pac] = mayor_p1_arr[total_pac]
					menor_arr[total_pac] = menor_p1_arr[total_pac]
					
					Si mayor_p2_arr[total_pac] > mayor_arr[total_pac] Entonces
						mayor_arr[total_pac] = mayor_p2_arr[total_pac]
					FinSi
					
					Si menor_p2_arr[total_pac] < menor_arr[total_pac] Entonces
						menor_arr[total_pac] = menor_p2_arr[total_pac]
					FinSi
					
					prom_p1_arr[total_pac] = prom_p1
					prom_p2_arr[total_pac] = prom_p2
					prom_arr[total_pac] = prom_final
					
					clasif_p1_arr[total_pac] = clasif_p1
					clasif_p2_arr[total_pac] = clasif_p2
					clasif_arr[total_pac] = clasif
					comp_arr[total_pac] = comp
					
					Escribir ""
					Escribir "========== RESUMEN DEL PACIENTE ", total_pac, " =========="
					Escribir "TOTAL GENERAL: ", total_pac_
					Escribir "PROMEDIO PERIODO 1: ", prom_p1
					Escribir "PROMEDIO PERIODO 2: ", prom_p2
					Escribir "PROMEDIO FINAL: ", prom_final
					Escribir "REGISTROS RECHAZADOS: ", rech_pac
					Escribir "REGISTROS ESPECIALES: ", esp_pac
					Escribir "MAYOR PRIORIDAD: ", mayor_arr[total_pac]
					Escribir "MENOR PRIORIDAD: ", menor_arr[total_pac]
					Escribir "CLASIFICACION PERIODO 1: ", clasif_p1
					Escribir "CLASIFICACION PERIODO 2: ", clasif_p2
					Escribir "CLASIFICACION FINAL: ", clasif
					Escribir "COMPARACION: ", comp
					
				FinPara
				
			"2":
				
				Si total_pac = 0 Entonces
					Escribir "No existen pacientes registrados."
				SiNo
					
					Escribir ""
					Escribir "========== INFORME GENERAL =========="
					
					Para i = 1 Hasta total_pac Hacer
						
						Escribir ""
						Escribir "-------- PACIENTE ", i, " --------"
						
						Para p = 1 Hasta 2 Hacer
							Escribir "PERIODO: ", p
							Escribir "TOTAL: ", total_per[i,p]
							Escribir "PROMEDIO: ", prom_per[i,p]
							Escribir "MAYOR PRIORIDAD: ", mayor_per[i,p]
							Escribir "MENOR PRIORIDAD: ", menor_per[i,p]
							Escribir "RECHAZADOS: ", rech_per[i,p]
							Escribir "ESPECIALES: ", esp_per[i,p]
							Escribir "CLASIFICACION: ", clasif_per[i,p]
						FinPara
						
						Escribir "TOTAL GENERAL: ", total_arr[i]
						Escribir "PROMEDIO FINAL: ", prom_arr[i]
						Escribir "RECHAZADOS: ", rech_arr[i]
						Escribir "ESPECIALES: ", esp_arr[i]
						Escribir "MAYOR PRIORIDAD: ", mayor_arr[i]
						Escribir "MENOR PRIORIDAD: ", menor_arr[i]
						Escribir "COMPARACION: ", comp_arr[i]
						Escribir "CLASIFICACION FINAL: ", clasif_arr[i]
						
					FinPara
					
					pac_may = 1
					pac_men = 1
					reg_may = mayor_arr[1]
					reg_men = menor_arr[1]
					prom_may = prom_arr[1]
					prom_men = prom_arr[1]
					cod_may = 1
					cod_men = 1
					
					Para i = 2 Hasta total_pac Hacer
						
						Si total_arr[i] > total_arr[pac_may] Entonces
							pac_may = i
						FinSi
						
						Si total_arr[i] < total_arr[pac_men] Entonces
							pac_men = i
						FinSi
						
						Si mayor_arr[i] > reg_may Entonces
							reg_may = mayor_arr[i]
							cod_may = i
						FinSi
						
						Si menor_arr[i] < reg_men Entonces
							reg_men = menor_arr[i]
							cod_men = i
						FinSi
						
						Si prom_arr[i] > prom_may Entonces
							prom_may = prom_arr[i]
						FinSi
						
						Si prom_arr[i] < prom_men Entonces
							prom_men = prom_arr[i]
						FinSi
						
					FinPara
					
					prom_gen = total_gen / val_gen
					porc_esp = (esp_gen / val_gen) * 100
					porc_rech = (rech_gen / (val_gen + rech_gen)) * 100
					
					Escribir ""
					Escribir "========== ESTADISTICAS GENERALES =========="
					Escribir "TOTAL DE PACIENTES: ", total_pac
					Escribir "TOTAL DE REGISTROS PROCESADOS: ", total_gen
					Escribir "TOTAL DE REGISTROS VALIDOS: ", val_gen
					Escribir "TOTAL DE REGISTROS RECHAZADOS: ", rech_gen
					Escribir "TOTAL DE REGISTROS ESPECIALES: ", esp_gen
					Escribir "PROMEDIO GENERAL: ", prom_gen
					
					Escribir ""
					Escribir "========== VALORES EXTREMOS =========="
					Escribir "MAYOR PRIORIDAD: ", mayor_gen
					Escribir "PACIENTE: ", cod_may
					Escribir "MENOR PRIORIDAD: ", menor_gen
					Escribir "PACIENTE: ", cod_men
					
					Escribir ""
					Escribir "========== PORCENTAJES =========="
					Escribir "PORCENTAJE DE REGISTROS ESPECIALES: ", porc_esp, "%"
					Escribir "PORCENTAJE DE REGISTROS RECHAZADOS: ", porc_rech, "%"
					
					Escribir ""
					Escribir "========== CLASIFICACIONES =========="
					Escribir "PRIORIDAD CRITICA: ", cont_crit
					Escribir "PRIORIDAD ALTA: ", cont_alta
					Escribir "PRIORIDAD MODERADA: ", cont_mod
					Escribir "PRIORIDAD BAJA: ", cont_baja
					Escribir "PRIORIDAD MUY BAJA: ", cont_muy_baja
					
					Escribir ""
					Escribir "========== COMPARACION DE PACIENTES =========="
					Escribir "MAYOR TOTAL: PACIENTE ", pac_may
					Escribir "TOTAL: ", total_arr[pac_may]
					Escribir "MENOR TOTAL: PACIENTE ", pac_men
					Escribir "TOTAL: ", total_arr[pac_men]
					
					Escribir ""
					Escribir "========== COMPARACION DE PROMEDIOS =========="
					Escribir "MAYOR PROMEDIO: ", prom_may
					Escribir "MENOR PROMEDIO: ", prom_men
					
				FinSi
				
			"3":
				Escribir "Operacion finalizada."
				
			De Otro Modo:
				Escribir "ERROR: Opcion no valida."
				
		FinSegun
		
		Si opc <> "3" Entonces
			Escribir ""
			Escribir "========== MENU PRINCIPAL =========="
			Escribir "1) Ingresar mas pacientes"
			Escribir "2) Consultar resultados generales"
			Escribir "3) Salir"
			Escribir "Seleccione una opcion: "
			Leer opc
		FinSi
		
	Hasta Que opc = "3"
	
	Escribir "Fin de la operacion."
	
FinAlgoritmo
