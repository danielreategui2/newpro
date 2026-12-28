
Algoritmo Ape_8y9
    Definir eje_x, eje_y, long, angulo Como Real
    Definir coordenadas, caracter_, dato1, dato2, direccion Como Cadena
    Definir i Como Entero
    Definir separador Como Logico
	Escribir "Para finalizar escriba: salir"
    Repetir
		eje_x = 0
        eje_y = 0
        dato1 = ""
        dato2 = ""
        coordenadas = ""
        caracter_ = ""
        separador = Falso
		
        Escribir "Ingrese las coordenadas rectangulares"
        Escribir "Recuerde separar los ejes con ;"
        
        Leer coordenadas
		
        Si Minusculas(coordenadas) <> "salir" Entonces
			
            Para i = 1 Hasta Longitud(coordenadas) Hacer
				
                caracter_ = Subcadena(coordenadas,i,i)
				
                Si caracter_ = ";" Entonces
					
                    separador = Verdadero
					
                SiNo
					
                    Si (caracter_ >= "0" Y caracter_ <= "9") Entonces
						
                        Si separador = Falso Entonces
                            dato1 = dato1 + caracter_
                        SiNo
                            dato2 = dato2 + caracter_
                        FinSi
						
                    SiNo
						
                        Si caracter_ = "." O caracter_ = "," Entonces
							
                            Si separador = Falso Entonces
                                dato1 = dato1 + "."
                            SiNo
                                dato2 = dato2 + "."
                            FinSi
							
                        SiNo
							
                            Si caracter_ = "-" Entonces
								
                                Si separador = Falso Entonces
                                    Si dato1 = "" Entonces
                                        dato1 = dato1 + caracter_
                                    FinSi
                                SiNo
                                    Si dato2 = "" Entonces
                                        dato2 = dato2 + caracter_
                                    FinSi
                                FinSi
								
                            FinSi
							
                        FinSi
						
                    FinSi
					
                FinSi
				
            FinPara
			
            Si separador = Verdadero Y dato1 <> "" Y dato2 <> "" Entonces
				
                eje_x = ConvertirANumero(dato1)
                eje_y = ConvertirANumero(dato2)
				
                long = RC((eje_x^2)+(eje_y^2))
				
                Escribir "Longitud del vector: ", long
				
                Si eje_x = 0 Y eje_y = 0 Entonces
					
                    Escribir "El vector no tiene direccion ni angulo"
					
                SiNo
					
                
					
                    Si eje_x = 0 Entonces
						
                        Si eje_y > 0 Entonces
                            angulo = 90
                        SiNo
                            angulo = 270
                        FinSi
						
                    SiNo
						
                        angulo = ATAN(eje_y/eje_x) * 180 / PI
						
                        Si eje_x < 0 Entonces
                            angulo = angulo + 180
                        SiNo
                            Si eje_y < 0 Entonces
                                angulo = angulo + 360
                            FinSi
                        FinSi
						
                    FinSi
					

					
                    Si eje_x > 0 Y eje_y > 0 Entonces
                        direccion = "Noreste"
                    FinSi
					Si eje_x < 0 Y eje_y > 0 Entonces
						direccion = "Noroeste"
                    Finsi
					Si eje_x < 0 Y eje_y < 0 Entonces
						direccion = "Suroeste"
					Finsi
                    Si eje_x > 0 Y eje_y < 0 Entonces
						direccion = "Sureste"
					FinSi
					Si eje_x > 0 Y eje_y = 0 Entonces
						direccion = "Este"
                    FinSi
					Si eje_x < 0 Y eje_y = 0 Entonces
						direccion = "Oeste"
					Finsi
					Si eje_x = 0 Y eje_y > 0 Entonces
						direccion = "Norte"
					Finsi
					Si eje_x = 0 Y eje_y < 0 Entonces
						direccion = "Sur"
					FinSi
					
                    Escribir "Direccion: ", direccion
                    Escribir "Angulo: ", angulo, " grados"
					
                FinSi
				
            SiNo
				
                Escribir "Error: coordenadas incorrectas"
				
            FinSi
			
        FinSi
		
    Hasta Que Minusculas(coordenadas) = "salir"
	
    Escribir "Programa finalizado"
	
FinAlgoritmo
