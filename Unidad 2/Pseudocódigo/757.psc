
Algoritmo Ej757_gestion_biblioteca
	
	Definir n_nuevos, total_lect, i, j, p, r Como Entero
	Definir total_proc, validados, rechazados Como Entero
	Definir mayor, menor, especiales Como Entero
	Definir rechazados_lect, especiales_lect Como Entero
	
	Definir total_gen, val_gen, rech_gen, esp_gen Como Entero
	Definir max_gen, min_gen, lect_max, lect_min Como Entero
	Definir mayor_tot, menor_tot, lect_mayor, lect_menor Como Entero
	
	Definir c_muy_alto, c_alto, c_moderado Como Entero
	Definir c_bajo, c_muy_bajo Como Entero
	
	Definir total_1, total_2 Como Entero
	Definir prom, prom_1, prom_2, prom_final Como Real
	Definir prom_gen, porc_esp, porc_rech Como Real
	Definir mayor_prom, menor_prom Como Real
	Definir lect_prom_mayor, lect_prom_menor Como Entero
	
	Definir clasif, clasif_1, clasif_2 Como Cadena
	Definir comp, entrada Como Cadena
	Definir op_ Como Entero
	
	Definir total_arr, rech_arr, esp_arr Como Entero
	Definir mayor_arr, menor_arr Como Entero
	Definir total_per, mayor_per, menor_per Como Entero
	Definir rech_per, esp_per Como Entero
	Definir prom_per, prom_arr Como Real
	Definir clasif_per, clasif_arr, comp_arr Como Cadena
	
	Dimension reg_arr[1000,2,5]
	Dimension total_per[1000,2]
	Dimension mayor_per[1000,2]
	Dimension menor_per[1000,2]
	Dimension rech_per[1000,2]
	Dimension esp_per[1000,2]
	Dimension prom_per[1000,2]
	Dimension clasif_per[1000,2]
	
	Dimension total_arr[1000]
	Dimension rech_arr[1000]
	Dimension esp_arr[1000]
	Dimension mayor_arr[1000]
	Dimension menor_arr[1000]
	Dimension prom_arr[1000]
	Dimension clasif_arr[1000]
	Dimension comp_arr[1000]
	
	total_lect = 0
	total_gen = 0
	val_gen = 0
	rech_gen = 0
	esp_gen = 0
	
	c_muy_alto = 0
	c_alto = 0
	c_moderado = 0
	c_bajo = 0
	c_muy_bajo = 0
	
	op_ = 1
	
	Repetir
		
		Escribir ""
		Escribir "========== SISTEMA DE GESTION BIBLIOTECARIA =========="
		Escribir "1. Ingresar nuevos lectores"
		Escribir "2. Consultar informes y estadisticas"
		Escribir "3. Salir"
		Escribir "Seleccione una opcion: "
		Leer op_
		
		Mientras op_ < 1 O op_ > 3 Hacer
			Escribir "ERROR: Seleccione una opcion entre 1 y 3."
			Leer op_
		FinMientras
		
		Segun op_ Hacer
			
			1:
				Si total_lect = 0 Entonces
					Escribir "Ingrese la cantidad de lectores: "
				SiNo
					Escribir "Ingrese cuantos lectores adicionales desea ingresar: "
				FinSi
				
				Leer entrada
				
				Mientras entrada = "" Hacer
					Escribir "ERROR: Ingrese una cantidad."
					Leer entrada
				FinMientras
				
				n_nuevos = ConvertirANumero(entrada)
				
				Mientras n_nuevos <= 0 O total_lect + n_nuevos > 1000 Hacer
					Escribir "ERROR: Ingrese una cantidad mayor a cero."
					Escribir "El limite es de 1000 lectores."
					Leer entrada
					n_nuevos = ConvertirANumero(entrada)
				FinMientras
				
				Para j = 1 Hasta n_nuevos Hacer
					
					total_lect = total_lect + 1
					
					total_1 = 0
					total_2 = 0
					rechazados_lect = 0
					especiales_lect = 0
					
					Escribir ""
					Escribir "========== LECTOR ", total_lect, " =========="
					
					Para p = 1 Hasta 2 Hacer
						
						total_proc = 0
						mayor = 0
						menor = 0
						validados = 0
						rechazados = 0
						especiales = 0
						
						Escribir ""
						Escribir "========== PERIODO ", p, " =========="
						Escribir "Ingrese los 5 registros de libros prestados."
						Escribir "Rango permitido: 0 a 30 libros."
						
						Para i = 1 Hasta 5 Hacer
							
							Repetir
								Escribir "Ingrese los libros del registro ", i, ": "
								Leer entrada
							Hasta Que entrada <> ""
							
							r = ConvertirANumero(entrada)
							
							Mientras r < 0 O r > 30 Hacer
								
								Escribir "ERROR: Valor fuera del rango."
								rechazados = rechazados + 1
								
								Repetir
									Escribir "Ingrese nuevamente el registro ", i, ": "
									Leer entrada
								Hasta Que entrada <> ""
								
								r = ConvertirANumero(entrada)
								
							FinMientras
							
							validados = validados + 1
							reg_arr[total_lect,p,i] = r
							
							Si i = 1 Entonces
								mayor = r
								menor = r
							SiNo
								Si r > mayor Entonces
									mayor = r
								FinSi
								
								Si r < menor Entonces
									menor = r
								FinSi
							FinSi
							
							total_proc = total_proc + r
							
							Si r = 30 Entonces
								especiales = especiales + 1
							FinSi
							
							Si total_gen + val_gen = 0 Entonces
								max_gen = r
								min_gen = r
							SiNo
								Si r > max_gen Entonces
									max_gen = r
								FinSi
								
								Si r < min_gen Entonces
									min_gen = r
								FinSi
							FinSi
							
							val_gen = val_gen + 1
							
						FinPara
						
						prom = total_proc / validados
						
						Si prom >= 25 Entonces
							clasif = "Prestamo muy alto"
						SiNo
							Si prom >= 20 Entonces
								clasif = "Prestamo alto"
							SiNo
								Si prom >= 15 Entonces
									clasif = "Prestamo moderado"
								SiNo
									Si prom >= 10 Entonces
										clasif = "Prestamo bajo"
									SiNo
										clasif = "Prestamo muy bajo"
									FinSi
								FinSi
							FinSi
						FinSi
						
						total_per[total_lect,p] = total_proc
						mayor_per[total_lect,p] = mayor
						menor_per[total_lect,p] = menor
						rech_per[total_lect,p] = rechazados
						esp_per[total_lect,p] = especiales
						prom_per[total_lect,p] = prom
						clasif_per[total_lect,p] = clasif
						
						Si p = 1 Entonces
							total_1 = total_proc
							prom_1 = prom
							clasif_1 = clasif
						SiNo
							total_2 = total_proc
							prom_2 = prom
							clasif_2 = clasif
						FinSi
						
						rechazados_lect = rechazados_lect + rechazados
						especiales_lect = especiales_lect + especiales
						
						rech_gen = rech_gen + rechazados
						esp_gen = esp_gen + especiales
						total_gen = total_gen + total_proc
						
						Escribir ""
						Escribir "-------- INFORME PARCIAL --------"
						Escribir "LECTOR: ", total_lect
						Escribir "PERIODO: ", p
						
						Para i = 1 Hasta 5 Hacer
							Escribir "REGISTRO ", i, ": ", reg_arr[total_lect,p,i], " libros"
						FinPara
						
						Escribir "TOTAL PROCESADO: ", total_proc
						Escribir "REGISTROS VALIDOS: ", validados
						Escribir "REGISTROS RECHAZADOS: ", rechazados
						Escribir "REGISTROS ESPECIALES: ", especiales
						Escribir "PROMEDIO: ", prom
						Escribir "MAYOR VALOR: ", mayor
						Escribir "MENOR VALOR: ", menor
						Escribir "CLASIFICACION: ", clasif
						
					FinPara
					
					prom_final = (prom_1 + prom_2) / 2
					
					Si prom_2 > prom_1 Entonces
						comp = "Aumento de prestamos"
					SiNo
						Si prom_2 < prom_1 Entonces
							comp = "Disminucion de prestamos"
						SiNo
							comp = "Prestamos iguales"
						FinSi
					FinSi
					
					Si prom_final >= 25 Entonces
						clasif = "Prestamo muy alto"
						c_muy_alto = c_muy_alto + 1
					SiNo
						Si prom_final >= 20 Entonces
							clasif = "Prestamo alto"
							c_alto = c_alto + 1
						SiNo
							Si prom_final >= 15 Entonces
								clasif = "Prestamo moderado"
								c_moderado = c_moderado + 1
							SiNo
								Si prom_final >= 10 Entonces
									clasif = "Prestamo bajo"
									c_bajo = c_bajo + 1
								SiNo
									clasif = "Prestamo muy bajo"
									c_muy_bajo = c_muy_bajo + 1
								FinSi
							FinSi
						FinSi
					FinSi
					
					total_arr[total_lect] = total_1 + total_2
					rech_arr[total_lect] = rechazados_lect
					esp_arr[total_lect] = especiales_lect
					prom_arr[total_lect] = prom_final
					clasif_arr[total_lect] = clasif
					comp_arr[total_lect] = comp
					
					mayor_arr[total_lect] = mayor_per[total_lect,1]
					menor_arr[total_lect] = menor_per[total_lect,1]
					
					Si mayor_per[total_lect,2] > mayor_arr[total_lect] Entonces
						mayor_arr[total_lect] = mayor_per[total_lect,2]
					FinSi
					
					Si menor_per[total_lect,2] < menor_arr[total_lect] Entonces
						menor_arr[total_lect] = menor_per[total_lect,2]
					FinSi
					
					Si total_lect = 1 Entonces
						mayor_tot = total_arr[total_lect]
						menor_tot = total_arr[total_lect]
						lect_mayor = total_lect
						lect_menor = total_lect
					SiNo
						Si total_arr[total_lect] > mayor_tot Entonces
							mayor_tot = total_arr[total_lect]
							lect_mayor = total_lect
						FinSi
						
						Si total_arr[total_lect] < menor_tot Entonces
							menor_tot = total_arr[total_lect]
							lect_menor = total_lect
						FinSi
					FinSi
					
					Escribir ""
					Escribir "========== RESUMEN DEL LECTOR ", total_lect, " =========="
					Escribir "TOTAL DE LIBROS: ", total_arr[total_lect]
					Escribir "PROMEDIO PERIODO 1: ", prom_1
					Escribir "PROMEDIO PERIODO 2: ", prom_2
					Escribir "PROMEDIO GENERAL: ", prom_final
					Escribir "REGISTROS RECHAZADOS: ", rechazados_lect
					Escribir "REGISTROS ESPECIALES: ", especiales_lect
					Escribir "MAYOR VALOR: ", mayor_arr[total_lect]
					Escribir "MENOR VALOR: ", menor_arr[total_lect]
					Escribir "CLASIFICACION: ", clasif
					Escribir "COMPARACION: ", comp
					
				FinPara
				
			2:
				Si total_lect = 0 Entonces
					Escribir "No existen lectores registrados."
				SiNo
					
					Escribir ""
					Escribir "========== INFORME GENERAL =========="
					
					Para j = 1 Hasta total_lect Hacer
						
						Escribir ""
						Escribir "========== LECTOR ", j, " =========="
						
						Para p = 1 Hasta 2 Hacer
							
							Escribir ""
							Escribir "PERIODO: ", p
							
							Para i = 1 Hasta 5 Hacer
								Escribir "REGISTRO ", i, ": ", reg_arr[j,p,i]
							FinPara
							
							Escribir "TOTAL: ", total_per[j,p]
							Escribir "PROMEDIO: ", prom_per[j,p]
							Escribir "MAYOR: ", mayor_per[j,p]
							Escribir "MENOR: ", menor_per[j,p]
							Escribir "RECHAZADOS: ", rech_per[j,p]
							Escribir "ESPECIALES: ", esp_per[j,p]
							Escribir "CLASIFICACION: ", clasif_per[j,p]
							
						FinPara
						
						Escribir "TOTAL GENERAL: ", total_arr[j]
						Escribir "PROMEDIO FINAL: ", prom_arr[j]
						Escribir "MAYOR REGISTRO: ", mayor_arr[j]
						Escribir "MENOR REGISTRO: ", menor_arr[j]
						Escribir "RECHAZADOS: ", rech_arr[j]
						Escribir "ESPECIALES: ", esp_arr[j]
						Escribir "CLASIFICACION: ", clasif_arr[j]
						Escribir "COMPARACION: ", comp_arr[j]
						
					FinPara
					
					mayor_prom = prom_arr[1]
					menor_prom = prom_arr[1]
					lect_prom_mayor = 1
					lect_prom_menor = 1
					
					Para i = 2 Hasta total_lect Hacer
						
						Si prom_arr[i] > mayor_prom Entonces
							mayor_prom = prom_arr[i]
							lect_prom_mayor = i
						FinSi
						
						Si prom_arr[i] < menor_prom Entonces
							menor_prom = prom_arr[i]
							lect_prom_menor = i
						FinSi
						
					FinPara
					
					prom_gen = total_gen / val_gen
					porc_esp = (esp_gen / val_gen) * 100
					
					Si (val_gen + rech_gen) > 0 Entonces
						porc_rech = (rech_gen / (val_gen + rech_gen)) * 100
					SiNo
						porc_rech = 0
					FinSi
					
					Escribir ""
					Escribir "========== ESTADISTICAS GENERALES =========="
					Escribir "TOTAL DE LECTORES: ", total_lect
					Escribir "TOTAL GENERAL DE LIBROS: ", total_gen
					Escribir "TOTAL DE REGISTROS VALIDOS: ", val_gen
					Escribir "TOTAL DE REGISTROS RECHAZADOS: ", rech_gen
					Escribir "TOTAL DE REGISTROS ESPECIALES: ", esp_gen
					Escribir "PROMEDIO GENERAL: ", prom_gen
					
					Escribir ""
					Escribir "========== VALORES EXTREMOS =========="
					Escribir "MAYOR REGISTRO: ", max_gen
					Escribir "MENOR REGISTRO: ", min_gen
					
					Escribir ""
					Escribir "========== PORCENTAJES =========="
					Escribir "PORCENTAJE DE REGISTROS ESPECIALES: ", porc_esp, "%"
					Escribir "PORCENTAJE DE REGISTROS RECHAZADOS: ", porc_rech, "%"
					
					Escribir ""
					Escribir "========== CLASIFICACIONES =========="
					Escribir "PRESTAMO MUY ALTO: ", c_muy_alto
					Escribir "PRESTAMO ALTO: ", c_alto
					Escribir "PRESTAMO MODERADO: ", c_moderado
					Escribir "PRESTAMO BAJO: ", c_bajo
					Escribir "PRESTAMO MUY BAJO: ", c_muy_bajo
					
					Escribir ""
					Escribir "========== COMPARACION DE LECTORES =========="
					Escribir "MAYOR TOTAL: LECTOR ", lect_mayor
					Escribir "TOTAL: ", mayor_tot
					Escribir "MENOR TOTAL: LECTOR ", lect_menor
					Escribir "TOTAL: ", menor_tot
					
					Escribir ""
					Escribir "========== COMPARACION DE PROMEDIOS =========="
					Escribir "MAYOR PROMEDIO: LECTOR ", lect_prom_mayor
					Escribir "PROMEDIO: ", mayor_prom
					Escribir "MENOR PROMEDIO: LECTOR ", lect_prom_menor
					Escribir "PROMEDIO: ", menor_prom
					
				FinSi
				
			3:
				Escribir "Operacion finalizada."
				
		FinSegun
		
	Hasta Que op_ = 3
	
	Escribir "Sistema finalizado correctamente."
	
FinAlgoritmo
