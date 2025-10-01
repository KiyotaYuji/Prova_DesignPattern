# Prova_DesignPattern
Prova de Padrões de Projeto, onde precisarei decidir entre métodos como factory, decorator, singleton, entre outros

ex1. Escolhi usar Factory pois o exercicio pede varios tipos de transportes, cada um com umma particularidade mas que são todos do mesmo objeto

ex2. Escolhi usar Abstract Factory pois o exercício pede vários tipos de processadores de pagamento (cartão, boleto, PIX), cada um com uma particularidade específica, mas que são todos do mesmo tipo de objeto (ProcessadorPagamento). Alem de atender ao requisito de não precisar conhecer o método de criação de cada objeto

ex3. Escolhi usar Observer pois o exercício pede um sistema onde leitores se inscrevem em tópicos e recebem notificações automáticas quando há novas notícias. E com o observer eu consigo exatamente isso uma ferramenta que fica cuidando de novos alertas e redireciona eles para os locais corretos

ex4. Escolhi usar Decorator pois o exercício pede um relatório básico que pode receber funcionalidades adicionais de forma opcional e flexível.

ex5. Escolhi usar Prototype + Factory pois o exercício pede gerar rapidamente cópias personalizáveis de modelos existentes sem recriar toda a estrutura do zero. O Prototype permite clonar eficientemente, enquanto o Factory (DocumentoRegistry) centraliza o gerenciamento dos protótipos disponíveis, facilitando a criação e adição de novos tipos de documento.
 
