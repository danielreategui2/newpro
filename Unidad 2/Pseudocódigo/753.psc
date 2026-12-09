
Algoritmo Ej753_administracion_inventario
	
    Definir n_productos, i, j, periodo, registro Como Entero
    Definir opcion_, contador Como Entero
    Definir stock, total_periodo, promedio_periodo Como Real
    Definir mayor, menor Como Real
    Definir rechazados, especiales Como Entero
    Definir total_general, promedio_general Como Real
    Definir mayor_general, menor_general Como Real
    Definir registros_validos, registros_rechazados Como Entero
    Definir contador_especiales Como Entero
    Definir alto, suficiente, moderado, bajo, critico Como Entero
    Definir total_periodos Como Entero
    Definir clasificacion Como Cadena
    Definir comparacion Como Cadena
	
    Dimension stock[100,2,5]
    Dimension total_periodo[100,2]
    Dimension promedio_periodo[100,2]
    Dimension mayor[100,2]
    Dimension menor[100,2]
    Dimension rechazados[100,2]
    Dimension especiales[100,2]
    Dimension clasificacion[100,2]
	
    n_productos = 0
    opcion_ = 1
	
    total_general = 0
    registros_validos = 0
    registros_rechazados = 0
    contador_especiales = 0
	
    alto = 0
    suficiente = 0
    moderado = 0
    bajo = 0
    critico = 0
	
    Mientras opcion_ <> 3 Hacer
		
        Escribir ""
        Escribir "===== SISTEMA DE ADMINISTRACION DE INVENTARIO ====="
        Escribir "1. Ingresar nuevo producto"
        Escribir "2. Consultar reportes"
        Escribir "3. Salir"
        Escribir "Seleccione una opcion:"
        Leer opcion_
		
        Segun opcion_ Hacer
			
            1:
                Si n_productos < 100 Entonces
					
                    n_productos = n_productos + 1
					
                    Escribir ""
                    Escribir "===== PRODUCTO ", n_productos, " ====="
					
                    Para periodo = 1 Hasta 2 Hacer
						
                        total_periodo[n_productos,periodo] = 0
                        rechazados[n_productos,periodo] = 0
                        especiales[n_productos,periodo] = 0
						
                        Escribir ""
                        Escribir "PERIODO ", periodo
						
                        Para registro = 1 Hasta 5 Hacer
							
                            Escribir "Ingrese la cantidad de unidades del registro ", registro, ":"
                            Leer stock[n_productos,periodo,registro]
							
                            Mientras stock[n_productos,periodo,registro] < 0 O stock[n_productos,periodo,registro] > 1000 Hacer
								
                                rechazados[n_productos,periodo] = rechazados[n_productos,periodo] + 1
                                registros_rechazados = registros_rechazados + 1
								
                                Escribir "Valor incorrecto. Ingrese una cantidad entre 0 y 1000:"
                                Leer stock[n_productos,periodo,registro]
								
                            FinMientras
							
                            total_periodo[n_productos,periodo] = total_periodo[n_productos,periodo] + stock[n_productos,periodo,registro]
							
                            registros_validos = registros_validos + 1
							
                            Si stock[n_productos,periodo,registro] = 1000 Entonces
                                especiales[n_productos,periodo] = especiales[n_productos,periodo] + 1
                                contador_especiales = contador_especiales + 1
                            FinSi
							
                            Si registro = 1 Entonces
                                mayor[n_productos,periodo] = stock[n_productos,periodo,registro]
                                menor[n_productos,periodo] = stock[n_productos,periodo,registro]
                            SiNo
                                Si stock[n_productos,periodo,registro] > mayor[n_productos,periodo] Entonces
                                    mayor[n_productos,periodo] = stock[n_productos,periodo,registro]
                                FinSi
								
                                Si stock[n_productos,periodo,registro] < menor[n_productos,periodo] Entonces
                                    menor[n_productos,periodo] = stock[n_productos,periodo,registro]
                                FinSi
                            FinSi
							
                        FinPara
						
                        promedio_periodo[n_productos,periodo] = total_periodo[n_productos,periodo] / 5
						
                        Si promedio_periodo[n_productos,periodo] >= 800 Entonces
                            clasificacion[n_productos,periodo] = "Stock alto"
                            alto = alto + 1
                        SiNo
                            Si promedio_periodo[n_productos,periodo] >= 600 Entonces
                                clasificacion[n_productos,periodo] = "Stock suficiente"
                                suficiente = suficiente + 1
                            SiNo
                                Si promedio_periodo[n_productos,periodo] >= 400 Entonces
                                    clasificacion[n_productos,periodo] = "Stock moderado"
                                    moderado = moderado + 1
                                SiNo
                                    Si promedio_periodo[n_productos,periodo] >= 200 Entonces
                                        clasificacion[n_productos,periodo] = "Stock bajo"
                                        bajo = bajo + 1
                                    SiNo
                                        clasificacion[n_productos,periodo] = "Stock critico"
                                        critico = critico + 1
                                    FinSi
                                FinSi
                            FinSi
                        FinSi
						
                        Escribir ""
                        Escribir "----- RESUMEN DEL PERIODO ", periodo, " -----"
                        Escribir "Total de unidades: ", total_periodo[n_productos,periodo]
                        Escribir "Promedio: ", promedio_periodo[n_productos,periodo]
                        Escribir "Mayor cantidad: ", mayor[n_productos,periodo]
                        Escribir "Menor cantidad: ", menor[n_productos,periodo]
                        Escribir "Registros rechazados: ", rechazados[n_productos,periodo]
                        Escribir "Registros especiales: ", especiales[n_productos,periodo]
                        Escribir "Clasificacion: ", clasificacion[n_productos,periodo]
						
                    FinPara
					
                    Escribir ""
                    Escribir "===== COMPARACION DE PERIODOS ====="
					
                    Si total_periodo[n_productos,1] > total_periodo[n_productos,2] Entonces
                        Escribir "El periodo 1 tuvo mayor cantidad de inventario."
                    SiNo
                        Si total_periodo[n_productos,1] < total_periodo[n_productos,2] Entonces
                            Escribir "El periodo 2 tuvo mayor cantidad de inventario."
                        SiNo
                            Escribir "Los dos periodos tuvieron la misma cantidad de inventario."
                        FinSi
                    FinSi
					
                SiNo
                    Escribir "Se alcanzo el limite maximo de productos."
                FinSi
				
            2:
                Si n_productos > 0 Entonces
					
                    Escribir ""
                    Escribir "========== REPORTE GENERAL =========="
					
                    total_general = 0
                    mayor_general = 0
                    menor_general = 1000
                    contador = 0
					
                    Para i = 1 Hasta n_productos Hacer
						
                        Escribir ""
                        Escribir "===== PRODUCTO ", i, " ====="
						
                        Para periodo = 1 Hasta 2 Hacer
							
                            Escribir "Periodo: ", periodo
                            Escribir "Total: ", total_periodo[i,periodo]
                            Escribir "Promedio: ", promedio_periodo[i,periodo]
                            Escribir "Mayor: ", mayor[i,periodo]
                            Escribir "Menor: ", menor[i,periodo]
                            Escribir "Rechazados: ", rechazados[i,periodo]
                            Escribir "Especiales: ", especiales[i,periodo]
                            Escribir "Clasificacion: ", clasificacion[i,periodo]
							
                            total_general = total_general + total_periodo[i,periodo]
							
                            Si mayor[i,periodo] > mayor_general Entonces
                                mayor_general = mayor[i,periodo]
                            FinSi
							
                            Si menor[i,periodo] < menor_general Entonces
                                menor_general = menor[i,periodo]
                            FinSi
							
                            contador = contador + 5
							
                        FinPara
						
                        Escribir "Comparacion del producto ", i, ":"
						
                        Si total_periodo[i,1] > total_periodo[i,2] Entonces
                            Escribir "El periodo 1 tuvo mayor inventario."
                        SiNo
                            Si total_periodo[i,1] < total_periodo[i,2] Entonces
                                Escribir "El periodo 2 tuvo mayor inventario."
                            SiNo
                                Escribir "Ambos periodos tuvieron el mismo inventario."
                            FinSi
                        FinSi
						
                    FinPara
					
                    promedio_general = total_general / contador
					
                    Escribir ""
                    Escribir "===== ESTADISTICAS GENERALES ====="
                    Escribir "Productos procesados: ", n_productos
                    Escribir "Registros validos: ", registros_validos
                    Escribir "Registros rechazados: ", registros_rechazados
                    Escribir "Registros especiales: ", contador_especiales
                    Escribir "Total general de unidades: ", total_general
                    Escribir "Promedio general: ", promedio_general
                    Escribir "Mayor cantidad registrada: ", mayor_general
                    Escribir "Menor cantidad registrada: ", menor_general
					
                    total_periodos = n_productos * 2
					
                    Escribir ""
                    Escribir "===== CLASIFICACION GENERAL ====="
                    Escribir "Stock alto: ", alto, " (", alto / total_periodos * 100, "%)"
                    Escribir "Stock suficiente: ", suficiente, " (", suficiente / total_periodos * 100, "%)"
                    Escribir "Stock moderado: ", moderado, " (", moderado / total_periodos * 100, "%)"
                    Escribir "Stock bajo: ", bajo, " (", bajo / total_periodos * 100, "%)"
                    Escribir "Stock critico: ", critico, " (", critico / total_periodos * 100, "%)"
					
                SiNo
                    Escribir "No existen productos registrados."
                FinSi
				
            3:
                Escribir "Saliendo del sistema..."
				
            De Otro Modo:
                Escribir "Opcion incorrecta. Seleccione una opcion del menu."
				
        FinSegun
		
    FinMientras
	
    Escribir "Sistema finalizado."
	
FinAlgoritmo
