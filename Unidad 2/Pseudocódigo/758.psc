
Algoritmo Ej758_control_consumo_electrico
	
	Definir n_nuevos, n_med, i, j, per, reg Como Entero
	Definir op_, val_, rech_, esp_ Como Entero
	Definir tot_, may_, men_ Como Entero
	Definir tot_gen, val_gen, rech_gen, esp_gen Como Entero
	Definir may_gen, men_gen, med_may, med_men Como Entero
	Definir per_may, per_men Como Entero
	Definir may_med, men_med, cod_may, cod_men Como Entero
	Definir tot_1, tot_2 Como Entero
	Definir cont_muy_alto, cont_alto, cont_moderado Como Entero
	Definir cont_bajo, cont_muy_bajo Como Entero
	Definir total_reg Como Entero
	
	Definir prom_, prom_gen, prom_1, prom_2 Como Real
	Definir prom_med, porc_esp, porc_rech Como Real
	Definir dif_ Como Real
	
	Definir ent_, clas_, comp_ Como Cadena
	
	Definir hay_datos Como Logico
	
	Definir consumo, tot_per, prom_per Como Real
	Definir may_per, men_per, rech_per, esp_per Como Entero
	Definir clas_per Como Cadena
	
	Dimension consumo[1000,2,5]
	Dimension tot_per[1000,2]
	Dimension prom_per[1000,2]
	Dimension may_per[1000,2]
	Dimension men_per[1000,2]
	Dimension rech_per[1000,2]
	Dimension esp_per[1000,2]
	Dimension clas_per[1000,2]
	Dimension tot_med_arr[1000]
	Dimension prom_med_arr[1000]
	Dimension comp_arr[1000]
	
	n_med = 0
	op_ = 1
	hay_datos = Falso
	
	tot_gen = 0
	val_gen = 0
	rech_gen = 0
	esp_gen = 0
	total_reg = 0
	
	cont_muy_alto = 0
	cont_alto = 0
	cont_moderado = 0
	cont_bajo = 0
	cont_muy_bajo = 0
	
	Repetir
		
		Escribir ""
		Escribir "======================================"
		Escribir "     SISTEMA DE CONSUMO ELECTRICO"
		Escribir "======================================"
		Escribir "1. Ingresar nuevos medidores"
		Escribir "2. Consultar resultados"
		Escribir "3. Salir"
		Escribir "Seleccione una opcion: "
		Leer op_
		
		Mientras op_ < 1 O op_ > 3 Hacer
			Escribir "ERROR: Seleccione una opcion entre 1 y 3."
			Leer op_
		FinMientras
		
		Segun op_ Hacer
			
			1:
				
				Si n_med = 0 Entonces
					Escribir "Ingrese cuantos medidores existen: "
				SiNo
					Escribir "Ingrese cuantos medidores adicionales desea ingresar: "
				FinSi
				
				Leer ent_
				n_nuevos = ConvertirANumero(ent_)
				
				Mientras n_nuevos <= 0 O n_med + n_nuevos > 1000 Hacer
					Escribir "ERROR: Ingrese una cantidad mayor a cero."
					Escribir "No puede superar los 1000 medidores."
					Leer ent_
					n_nuevos = ConvertirANumero(ent_)
				FinMientras
				
				Para j = 1 Hasta n_nuevos Hacer
					
					n_med = n_med + 1
					
					tot_med_arr[n_med] = 0
					
					Escribir ""
					Escribir "========== MEDIDOR ", n_med, " =========="
					
					Para per = 1 Hasta 2 Hacer
						
						tot_ = 0
						may_ = 0
						men_ = 0
						val_ = 0
						rech_ = 0
						esp_ = 0
						
						Escribir ""
						Escribir "========== PERIODO ", per, " =========="
						Escribir "Ingrese los 5 registros de consumo."
						Escribir "Rango permitido: 1 a 1000 kWh."
						
						Para i = 1 Hasta 5 Hacer
							
							Repetir
								Escribir "Ingrese el registro ", i, ": "
								Leer ent_
							Hasta Que ent_ <> ""
							
							reg = ConvertirANumero(ent_)
							
							Mientras reg < 1 O reg > 1000 Hacer
								
								Escribir "ERROR: Consumo fuera del rango permitido."
								rech_ = rech_ + 1
								rech_gen = rech_gen + 1
								
								Escribir "Ingrese nuevamente el registro ", i, ": "
								Leer ent_
								reg = ConvertirANumero(ent_)
								
							FinMientras
							
							val_ = val_ + 1
							val_gen = val_gen + 1
							total_reg = total_reg + 1
							
							consumo[n_med,per,i] = reg
							
							tot_ = tot_ + reg
							
							Si i = 1 Entonces
								may_ = reg
								men_ = reg
							SiNo
								Si reg > may_ Entonces
									may_ = reg
								FinSi
								
								Si reg < men_ Entonces
									men_ = reg
								FinSi
							FinSi
							
							Si reg = 1000 Entonces
								esp_ = esp_ + 1
								esp_gen = esp_gen + 1
							FinSi
							
							Si total_reg = 1 Entonces
								may_gen = reg
								men_gen = reg
								med_may = n_med
								med_men = n_med
								per_may = per
								per_men = per
							SiNo
								Si reg > may_gen Entonces
									may_gen = reg
									med_may = n_med
									per_may = per
								FinSi
								
								Si reg < men_gen Entonces
									men_gen = reg
									med_men = n_med
									per_men = per
								FinSi
							FinSi
							
						FinPara
						
						prom_ = tot_ / val_
						
						Si prom_ >= 800 Entonces
							clas_ = "Consumo muy alto"
							cont_muy_alto = cont_muy_alto + 1
						SiNo
							Si prom_ >= 600 Entonces
								clas_ = "Consumo alto"
								cont_alto = cont_alto + 1
							SiNo
								Si prom_ >= 400 Entonces
									clas_ = "Consumo moderado"
									cont_moderado = cont_moderado + 1
								SiNo
									Si prom_ >= 200 Entonces
										clas_ = "Consumo bajo"
										cont_bajo = cont_bajo + 1
									SiNo
										clas_ = "Consumo muy bajo"
										cont_muy_bajo = cont_muy_bajo + 1
									FinSi
								FinSi
							FinSi
						FinSi
						
						tot_per[n_med,per] = tot_
						prom_per[n_med,per] = prom_
						may_per[n_med,per] = may_
						men_per[n_med,per] = men_
						rech_per[n_med,per] = rech_
						esp_per[n_med,per] = esp_
						clas_per[n_med,per] = clas_
						
						tot_med_arr[n_med] = tot_med_arr[n_med] + tot_
						tot_gen = tot_gen + tot_
						
						Escribir ""
						Escribir "------ INFORME PARCIAL ------"
						Escribir "MEDIDOR: ", n_med
						Escribir "PERIODO: ", per
						Escribir "TOTAL PROCESADO: ", tot_, " kWh"
						Escribir "REGISTROS VALIDOS: ", val_
						Escribir "REGISTROS RECHAZADOS: ", rech_
						Escribir "REGISTROS ESPECIALES: ", esp_
						Escribir "PROMEDIO: ", prom_, " kWh"
						Escribir "MAYOR CONSUMO: ", may_, " kWh"
						Escribir "MENOR CONSUMO: ", men_, " kWh"
						Escribir "CLASIFICACION: ", clas_
						
					FinPara
					
					prom_ = (prom_per[n_med,1] + prom_per[n_med,2]) / 2
					
					tot_ = tot_per[n_med,1] + tot_per[n_med,2]
					
					Si tot_per[n_med,2] > tot_per[n_med,1] Entonces
						comp_ = "El consumo aumento"
					SiNo
						Si tot_per[n_med,2] < tot_per[n_med,1] Entonces
							comp_ = "El consumo disminuyo"
						SiNo
							comp_ = "El consumo se mantuvo"
						FinSi
					FinSi
					
					Si n_med = 1 Entonces
						may_med = tot_med_arr[n_med]
						men_med = tot_med_arr[n_med]
						cod_may = n_med
						cod_men = n_med
					SiNo
						Si tot_med_arr[n_med] > may_med Entonces
							may_med = tot_med_arr[n_med]
							cod_may = n_med
						FinSi
						
						Si tot_med_arr[n_med] < men_med Entonces
							men_med = tot_med_arr[n_med]
							cod_men = n_med
						FinSi
					FinSi
					
					prom_med = tot_ / 10
					prom_med_arr[n_med] = prom_med
					comp_arr[n_med] = comp_
					
					Escribir ""
					Escribir "========== RESUMEN DEL MEDIDOR =========="
					Escribir "MEDIDOR: ", n_med
					Escribir "TOTAL PERIODO 1: ", tot_per[n_med,1]
					Escribir "TOTAL PERIODO 2: ", tot_per[n_med,2]
					Escribir "TOTAL GENERAL: ", tot_
					Escribir "PROMEDIO GENERAL: ", prom_med
					Escribir "COMPARACION: ", comp_
					
				FinPara
				
				hay_datos = Verdadero
				
				Escribir ""
				Escribir "Procesamiento finalizado."
				Escribir "Seleccione la opcion 2 para consultar el informe general."
				
			2:
				
				Si hay_datos = Falso Entonces
					Escribir "ERROR: Primero debe ingresar medidores."
				SiNo
					
					Escribir ""
					Escribir "========== INFORME GENERAL =========="
					
					Para i = 1 Hasta n_med Hacer
						
						Escribir ""
						Escribir "-------- MEDIDOR ", i, " --------"
						
						Para per = 1 Hasta 2 Hacer
							
							Escribir "PERIODO: ", per
							
							Para reg = 1 Hasta 5 Hacer
								Escribir "REGISTRO ", reg, ": ", consumo[i,per,reg], " kWh"
							FinPara
							
							Escribir "TOTAL: ", tot_per[i,per], " kWh"
							Escribir "PROMEDIO: ", prom_per[i,per], " kWh"
							Escribir "MAYOR: ", may_per[i,per], " kWh"
							Escribir "MENOR: ", men_per[i,per], " kWh"
							Escribir "RECHAZADOS: ", rech_per[i,per]
							Escribir "ESPECIALES: ", esp_per[i,per]
							Escribir "CLASIFICACION: ", clas_per[i,per]
							
						FinPara
						
						Escribir "TOTAL DEL MEDIDOR: ", tot_med_arr[i]
						Escribir "PROMEDIO DEL MEDIDOR: ", prom_med_arr[i]
						Escribir "COMPARACION: ", comp_arr[i]
						
					FinPara
					
					mayor_prom = prom_med_arr[1]
					menor_prom = prom_med_arr[1]
					med_may = 1
					med_men = 1
					
					Para i = 2 Hasta n_med Hacer
						
						Si prom_med_arr[i] > mayor_prom Entonces
							mayor_prom = prom_med_arr[i]
							med_may = i
						FinSi
						
						Si prom_med_arr[i] < menor_prom Entonces
							menor_prom = prom_med_arr[i]
							med_men = i
						FinSi
						
					FinPara
					
					prom_gen = tot_gen / val_gen
					
					porc_esp = (esp_gen * 100) / val_gen
					
					Si val_gen + rech_gen > 0 Entonces
						porc_rech = (rech_gen * 100) / (val_gen + rech_gen)
					SiNo
						porc_rech = 0
					FinSi
					
					Escribir ""
					Escribir "========== ESTADISTICAS GENERALES =========="
					Escribir "TOTAL DE MEDIDORES: ", n_med
					Escribir "TOTAL GENERAL: ", tot_gen, " kWh"
					Escribir "PROMEDIO GENERAL: ", prom_gen, " kWh"
					Escribir "REGISTROS VALIDOS: ", val_gen
					Escribir "REGISTROS RECHAZADOS: ", rech_gen
					Escribir "REGISTROS ESPECIALES: ", esp_gen
					
					Escribir ""
					Escribir "========== VALORES EXTREMOS =========="
					Escribir "MAYOR CONSUMO: ", may_gen, " kWh"
					Escribir "MEDIDOR: ", med_may
					Escribir "PERIODO: ", per_may
					Escribir "MENOR CONSUMO: ", men_gen, " kWh"
					Escribir "MEDIDOR: ", med_men
					Escribir "PERIODO: ", per_men
					
					Escribir ""
					Escribir "========== PORCENTAJES =========="
					Escribir "PORCENTAJE DE REGISTROS ESPECIALES: ", porc_esp, "%"
					Escribir "PORCENTAJE DE REGISTROS RECHAZADOS: ", porc_rech, "%"
					
					Escribir ""
					Escribir "========== CLASIFICACIONES =========="
					Escribir "CONSUMO MUY ALTO: ", cont_muy_alto
					Escribir "CONSUMO ALTO: ", cont_alto
					Escribir "CONSUMO MODERADO: ", cont_moderado
					Escribir "CONSUMO BAJO: ", cont_bajo
					Escribir "CONSUMO MUY BAJO: ", cont_muy_bajo
					
					Escribir ""
					Escribir "========== COMPARACION ENTRE MEDIDORES =========="
					Escribir "MEDIDOR CON MAYOR CONSUMO: ", cod_may
					Escribir "TOTAL: ", may_med, " kWh"
					Escribir "MEDIDOR CON MENOR CONSUMO: ", cod_men
					Escribir "TOTAL: ", men_med, " kWh"
					
					Escribir ""
					Escribir "========== COMPARACION DE PROMEDIOS =========="
					Escribir "MAYOR PROMEDIO: MEDIDOR ", med_may
					Escribir "PROMEDIO: ", mayor_prom
					Escribir "MENOR PROMEDIO: MEDIDOR ", med_men
					Escribir "PROMEDIO: ", menor_prom
					
				FinSi
				
			3:
				Escribir "Gracias por utilizar el sistema."
				Escribir "Programa finalizado correctamente."
				
		FinSegun
		
	Hasta Que op_ = 3
	
FinAlgoritmo
