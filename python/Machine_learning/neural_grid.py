class Neuron:
    def __init__(self):
        self.weight = 0
        self.bias = 0
        self.learning_rate = 0.01

    def sigmoif(self, z: float):
        return 1.0 / (1.0 + exp(-z))

    def predict(self, x):
        z: float = self.weight * x + self.bias
        return sigmoid(z)

    def train(self, x: list[float], target:list[float]):
        db: float = 0
        dw: float = 0
        for i in range(len(target)):
            prediction: float = predict(x[i])
            dw += (prediction - y[i])*y[i]*(1 - y[i])*x[i]
            db += 
