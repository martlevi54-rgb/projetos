class Neuron:
    def __init__(self) -> Neuron:
        self.weight: float = 0
        self.bias: float = 0
        self.learning_rate: float = 0.01

    def predict(self, x: float) -> float:
        return self.weight * x + self.bias

    def train(self, x: list[float], y: list[float]) -> None:
        db: float = 0
        dw: float = 0
        for i in range(len(y)):
            prediction: float = self.predict(x[i])
            error: float = (prediction - y[i])
            db += error
            dw += error * x[i]
        self.weight -= self.learning_rate * dw
        self.bias -= self.learning_rate * db

x: list[float] = [1, 2, 3, 4, 5]
y: list[float] = [2, 4, 6, 8, 10]
neuron: Neuron = Neuron()
for i in range(1000):
    neuron.train(x, y)
    if i % 100 == 0:
        print(f"Weight: {neuron.weight} || bias: {neuron.bias} || attempt: {i}")
print("Digite um valor qualquer")
print(neuron.predict(float(input())))
