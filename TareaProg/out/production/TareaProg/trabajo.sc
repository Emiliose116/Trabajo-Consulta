def integracion(f: Double => Double, a: Double, b: Double): Double = {
  val xBarra = (a + b) / 2
  (b - a) * (f(a) + 4 * f(xBarra) + f(b)) / 6
}

def calcularError(esperado: Double, obtenido: Double): Double = {
  val error = esperado - obtenido
  if (error < 0) -error else error
}



val f1 = (x: Double) => -x*x + 8*x - 12
val resultado1 = integracion(f1, 3, 5)
val error1 = calcularError(7.33, resultado1)

val f2 = (x: Double) => 3*x*x
val resultado2 = integracion(f2, 0, 2)
val error2 = calcularError(8.0, resultado2)

val f3 = (x: Double) => x + 2*x*x - x*x*x + 5*x*x*x*x
val resultado3 = integracion(f3, -1, 1)
val error3 = calcularError(3.333, resultado3)

val f4 = (x: Double) => (2*x + 1) / (x*x + x)
val resultado4 = integracion(f4, 1, 2)
val error4 = calcularError(1.09861, resultado4)

val f5 = (x: Double) => Math.exp(x)
val resultado5 = integracion(f5, 0, 1)
val error5 = calcularError(1.71828, resultado5)

val f6 = (x: Double) => 1 / (x - 1)
val resultado6 = integracion(f6, 2, 3)
val error6 = calcularError(0.828427, resultado6)

val f7 = (x: Double) => 1 / (1 + x*x)
val resultado7 = integracion(f7, 0, 1)
val error7 = calcularError(0.785398, resultado7)