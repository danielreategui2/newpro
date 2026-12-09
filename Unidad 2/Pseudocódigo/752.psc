
Algoritmo Ej752_control_ventas_comerciales
	
	Definir n_vendedores, i, j, registro Como Entero
	Definir contador_vendedores, periodo, opc Como Entero
	Definir total_procesado, cantidad_registros_validados Como Entero
	Definir cantidad_registros_rechazados Como Entero
	Definir mayor_val, menor_val, clasificacion_final Como Entero
	Definir total_general, total_validos, total_rechazados Como Entero
	Definir contador_registros_general, registros_especiales Como Entero
	Definir mayor_general, menor_general Como Entero
	Definir mayor_vendedor, menor_vendedor Como Entero
	Definir codigo_mayor, codigo_menor Como Entero
	Definir total_periodo1, total_periodo2 Como Entero
	Definir clasificaciones Como Entero
	
	Definir promedio, promedio_general, diferencia Como Real
	Definir porcentaje_validos, porcentaje_rechazados Como Real
	
	Definir entrada, clasificacion_texto Como Cadena
	Definir resultado_comparacion Como Cadena
	Definir hay_datos Como Logico
	
	Definir ventas Como Entero
	Definir total_periodo, total_vendedor Como Entero
	Definir promedio_periodo Como Real
	Definir mayor_periodo, menor_periodo Como Entero
	Definir rechazados_periodo Como Entero
	Definir clasificacion_periodo Como Entero
	
	hay_datos = Falso
	opc = 0
	n_vendedores = 0
	i = 0
	j = 0
	registro = 0
	contador_vendedores = 0
	periodo = 0
	total_procesado = 0
	cantidad_registros_validados = 0
	cantidad_registros_rechazados = 0
	mayor_val = 0
	menor_val = 0
	clasificacion_final = 0
	total_general = 0
	total_validos = 0
	total_rechazados = 0
	contador_registros_general = 0
	registros_especiales = 0
	mayor_general = 0
	menor_general = 0
	mayor_vendedor = 0
	menor_vendedor = 0
	codigo_mayor = 0
	codigo_menor = 0
	total_periodo1 = 0
	total_periodo2 = 0
	promedio = 0.0
	promedio_general = 0.0
	diferencia = 0.0
	porcentaje_validos = 0.0
	porcentaje_rechazados = 0.0
	entrada = ""
	clasificacion_texto = ""
	resultado_comparacion = ""
	
	Repetir
		
		Escribir ""
		Escribir "======================================"
		Escribir "     SISTEMA DE CONTROL DE VENTAS"
		Escribir "======================================"
		Escribir "1. Ingresar nuevos vendedores"
		Escribir "2. Consultar resultados"
		Escribir "3. Salir"
		Escribir "======================================"
		Escribir "Seleccione una opcion: "
		Leer opc
		
		Mientras (opc < 1 O opc > 3) Hacer
			Escribir "ERROR: seleccione una opcion entre 1 y 3"
			Leer opc
		FinMientras
		
		Segun opc Hacer
			
			1:
				
				Escribir "Ingrese cuantos vendedores existen: "
				Leer n_vendedores
				
				Mientras n_vendedores <= 0 Hacer
					Escribir "ERROR: debe ingresar al menos un vendedor."
					Escribir "Ingrese nuevamente la cantidad: "
					Leer n_vendedores
				FinMientras
				
				Dimension ventas[n_vendedores,2,5]
				Dimension total_periodo[n_vendedores,2]
				Dimension total_vendedor[n_vendedores]
				Dimension promedio_periodo[n_vendedores,2]
				Dimension mayor_periodo[n_vendedores,2]
				Dimension menor_periodo[n_vendedores,2]
				Dimension rechazados_periodo[n_vendedores,2]
				Dimension clasificacion_periodo[n_vendedores,2]
				Dimension clasificaciones[5]
				
				total_general = 0
				total_validos = 0
				total_rechazados = 0
				contador_registros_general = 0
				registros_especiales = 0
				mayor_general = 0
				menor_general = 0
				mayor_vendedor = 0
				menor_vendedor = 0
				codigo_mayor = 0
				codigo_menor = 0
				
				Para j = 1 Hasta 5 Hacer
					clasificaciones[j] = 0
				FinPara
				
				Para contador_vendedores = 1 Hasta n_vendedores Hacer
					
					total_vendedor[contador_vendedores] = 0
					
					Escribir ""
					Escribir "========== VENDEDOR ", contador_vendedores, " =========="
					
					Para periodo = 1 Hasta 2 Hacer
						
						total_procesado = 0
						mayor_val = 0
						menor_val = 0
						cantidad_registros_validados = 0
						cantidad_registros_rechazados = 0
						
						Escribir ""
						Escribir "========== PERIODO ", periodo, " =========="
						Escribir "Valores permitidos: 100 a 5000 dolares"
						
						Para i = 1 Hasta 5 Hacer
							
							Escribir "Ingrese la venta del registro ", i, ": "
							Leer registro
							
							Mientras (registro < 100 O registro > 5000) Hacer
								
								Escribir "ERROR: venta fuera del rango permitido."
								Escribir "Ingrese nuevamente el registro ", i, ": "
								Leer registro
								
								cantidad_registros_rechazados = cantidad_registros_rechazados + 1
								
							FinMientras
							
							ventas[contador_vendedores,periodo,i] = registro
							
							cantidad_registros_validados = cantidad_registros_validados + 1
							total_procesado = total_procesado + ventas[contador_vendedores,periodo,i]
							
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
							
							Si registro > 4000 Entonces
								registros_especiales = registros_especiales + 1
							FinSi
							
							contador_registros_general = contador_registros_general + 1
							
							Si contador_registros_general = 1 Entonces
								mayor_general = registro
								menor_general = registro
							SiNo
								Si registro > mayor_general Entonces
									mayor_general = registro
								FinSi
								
								Si registro < menor_general Entonces
									menor_general = registro
								FinSi
							FinSi
							
						FinPara
						
						total_validos = total_validos + cantidad_registros_validados
						total_rechazados = total_rechazados + cantidad_registros_rechazados
						
						promedio = total_procesado / cantidad_registros_validados
						
						Si promedio >= 4000 Entonces
							clasificacion_final = 1
							clasificacion_texto = "Excelente"
						SiNo
							Si promedio >= 3000 Entonces
								clasificacion_final = 2
								clasificacion_texto = "Muy bueno"
							SiNo
								Si promedio >= 2000 Entonces
									clasificacion_final = 3
									clasificacion_texto = "Bueno"
								SiNo
									Si promedio >= 1000 Entonces
										clasificacion_final = 4
										clasificacion_texto = "Regular"
									SiNo
										clasificacion_final = 5
										clasificacion_texto = "Deficiente"
									FinSi
								FinSi
							FinSi
						FinSi
						
						clasificaciones[clasificacion_final] = clasificaciones[clasificacion_final] + 1
						
						total_periodo[contador_vendedores,periodo] = total_procesado
						promedio_periodo[contador_vendedores,periodo] = promedio
						mayor_periodo[contador_vendedores,periodo] = mayor_val
						menor_periodo[contador_vendedores,periodo] = menor_val
						rechazados_periodo[contador_vendedores,periodo] = cantidad_registros_rechazados
						clasificacion_periodo[contador_vendedores,periodo] = clasificacion_final
						
						total_vendedor[contador_vendedores] = total_vendedor[contador_vendedores] + total_procesado
						total_general = total_general + total_procesado
						
						Escribir ""
						Escribir "------ INFORME PARCIAL ------"
						Escribir "VENDEDOR: ", contador_vendedores
						Escribir "PERIODO: ", periodo
						
						Para i = 1 Hasta 5 Hacer
							Escribir "REGISTRO ", i, ": $", ventas[contador_vendedores,periodo,i]
						FinPara
						
						Escribir "TOTAL PROCESADO: $", total_procesado
						Escribir "REGISTROS VALIDOS: ", cantidad_registros_validados
						Escribir "REGISTROS RECHAZADOS: ", cantidad_registros_rechazados
						Escribir "PROMEDIO: $", promedio
						Escribir "MAYOR VENTA: $", mayor_val
						Escribir "MENOR VENTA: $", menor_val
						Escribir "CLASIFICACION: ", clasificacion_texto
						
					FinPara
					
					total_periodo1 = total_periodo[contador_vendedores,1]
					total_periodo2 = total_periodo[contador_vendedores,2]
					diferencia = total_periodo2 - total_periodo1
					
					Escribir ""
					Escribir "------ COMPARACION DE PERIODOS ------"
					Escribir "VENDEDOR: ", contador_vendedores
					Escribir "TOTAL PERIODO 1: $", total_periodo1
					Escribir "TOTAL PERIODO 2: $", total_periodo2
					Escribir "DIFERENCIA: $", diferencia
					
					Si total_periodo2 > total_periodo1 Entonces
						Escribir "RESULTADO: Las ventas aumentaron."
					SiNo
						Si total_periodo2 < total_periodo1 Entonces
							Escribir "RESULTADO: Las ventas disminuyeron."
						SiNo
							Escribir "RESULTADO: Las ventas se mantuvieron."
						FinSi
					FinSi
					
					Si contador_vendedores = 1 Entonces
						mayor_vendedor = total_vendedor[contador_vendedores]
						menor_vendedor = total_vendedor[contador_vendedores]
						codigo_mayor = contador_vendedores
						codigo_menor = contador_vendedores
					SiNo
						Si total_vendedor[contador_vendedores] > mayor_vendedor Entonces
							mayor_vendedor = total_vendedor[contador_vendedores]
							codigo_mayor = contador_vendedores
						FinSi
						
						Si total_vendedor[contador_vendedores] < menor_vendedor Entonces
							menor_vendedor = total_vendedor[contador_vendedores]
							codigo_menor = contador_vendedores
						FinSi
					FinSi
					
					Escribir "TOTAL DEL VENDEDOR: $", total_vendedor[contador_vendedores]
					
				FinPara
				
				promedio_general = total_general / total_validos
				
				porcentaje_validos = (total_validos * 100) / (total_validos + total_rechazados)
				
				Si (total_validos + total_rechazados) > 0 Entonces
					porcentaje_rechazados = (total_rechazados * 100) / (total_validos + total_rechazados)
				SiNo
					porcentaje_rechazados = 0
				FinSi
				
				hay_datos = Verdadero
				
				Escribir ""
				Escribir "======================================"
				Escribir "       PROCESAMIENTO FINALIZADO"
				Escribir "======================================"
				Escribir "Seleccione la opcion 2 para consultar el informe general."
				
			2:
				
				Si hay_datos = Falso Entonces
					Escribir "ERROR: primero debe ingresar vendedores."
				SiNo
					
					Escribir ""
					Escribir "======================================"
					Escribir "         INFORME GENERAL"
					Escribir "======================================"
					
					Para contador_vendedores = 1 Hasta n_vendedores Hacer
						
						Escribir ""
						Escribir "------ VENDEDOR ", contador_vendedores, " ------"
						
						Para periodo = 1 Hasta 2 Hacer
							
							Escribir "PERIODO: ", periodo
							
							Para i = 1 Hasta 5 Hacer
								Escribir "REGISTRO ", i, ": $", ventas[contador_vendedores,periodo,i]
							FinPara
							
							Escribir "TOTAL: $", total_periodo[contador_vendedores,periodo]
							Escribir "PROMEDIO: $", promedio_periodo[contador_vendedores,periodo]
							Escribir "MAYOR VENTA: $", mayor_periodo[contador_vendedores,periodo]
							Escribir "MENOR VENTA: $", menor_periodo[contador_vendedores,periodo]
							Escribir "RECHAZADOS: ", rechazados_periodo[contador_vendedores,periodo]
							
							Segun clasificacion_periodo[contador_vendedores,periodo] Hacer
								1:
									clasificacion_texto = "Excelente"
								2:
									clasificacion_texto = "Muy bueno"
								3:
									clasificacion_texto = "Bueno"
								4:
									clasificacion_texto = "Regular"
								5:
									clasificacion_texto = "Deficiente"
							FinSegun
							
							Escribir "CLASIFICACION: ", clasificacion_texto
							
						FinPara
						
						Escribir "TOTAL DEL VENDEDOR: $", total_vendedor[contador_vendedores]
						
						diferencia = total_periodo[contador_vendedores,2] - total_periodo[contador_vendedores,1]
						
						Escribir "DIFERENCIA ENTRE PERIODOS: $", diferencia
						
						Si diferencia > 0 Entonces
							Escribir "COMPARACION: Aumento de ventas"
						SiNo
							Si diferencia < 0 Entonces
								Escribir "COMPARACION: Disminucion de ventas"
							SiNo
								Escribir "COMPARACION: Ventas iguales"
							FinSi
						FinSi
						
					FinPara
					
					Escribir ""
					Escribir "======================================"
					Escribir "        ESTADISTICAS GENERALES"
					Escribir "======================================"
					
					Escribir "CANTIDAD DE VENDEDORES: ", n_vendedores
					Escribir "TOTAL GENERAL VENDIDO: $", total_general
					Escribir "PROMEDIO GENERAL: $", promedio_general
					Escribir "TOTAL DE REGISTROS VALIDOS: ", total_validos
					Escribir "TOTAL DE REGISTROS RECHAZADOS: ", total_rechazados
					Escribir "PORCENTAJE DE REGISTROS VALIDOS: ", porcentaje_validos, "%"
					Escribir "PORCENTAJE DE REGISTROS RECHAZADOS: ", porcentaje_rechazados, "%"
					Escribir "MAYOR VENTA GENERAL: $", mayor_general
					Escribir "MENOR VENTA GENERAL: $", menor_general
					Escribir "REGISTROS SUPERIORES A $4000: ", registros_especiales
					
					Escribir ""
					Escribir "------ CLASIFICACIONES ------"
					Escribir "EXCELENTE: ", clasificaciones[1]
					Escribir "MUY BUENO: ", clasificaciones[2]
					Escribir "BUENO: ", clasificaciones[3]
					Escribir "REGULAR: ", clasificaciones[4]
					Escribir "DEFICIENTE: ", clasificaciones[5]
					
					Escribir ""
					Escribir "------ COMPARACION ENTRE VENDEDORES ------"
					Escribir "VENDEDOR CON MAYORES VENTAS: ", codigo_mayor
					Escribir "TOTAL VENDIDO: $", mayor_vendedor
					Escribir "VENDEDOR CON MENORES VENTAS: ", codigo_menor
					Escribir "TOTAL VENDIDO: $", menor_vendedor
					
				FinSi
				
			3:
				Escribir "Gracias por utilizar el sistema de ventas."
				Escribir "Programa finalizado correctamente."
				
		FinSegun
		
	Hasta Que opc = 3
	
FinAlgoritmo
