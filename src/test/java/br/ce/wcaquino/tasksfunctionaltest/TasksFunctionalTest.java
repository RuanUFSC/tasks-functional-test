package br.ce.wcaquino.tasksfunctionaltest;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TasksFunctionalTest {

    private WebDriver acessarAplicacao() {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8001/tasks");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    // Removidos para não ter problemas de paralelismo
    // @Before
    // public void setup() {
    //     WebDriver driver = new ChromeDriver();
    //     driver.navigate().to("http://localhost:8001/tasks");
    //     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    // }
    // @After
    // public void teardown() {
    //     if (driver != null) {
    //         driver.quit();
    //     }
    // }

    @Test
    public void deveAcessarPaginaInicial() {
        WebDriver driver = acessarAplicacao();
        try {
            String title = driver.getTitle();
            assertNotNull(title);
        } finally {
            // fechar o navegador
            driver.quit();
        }
    }

    @Test
    public void deveSalvarTarefaComSucesso() {
        WebDriver driver = acessarAplicacao();
        try {
            // clicar em adicionar todo
            driver.findElement(By.id("addTodo")).click();
            // escrever descrição
            driver.findElement(By.id("task")).sendKeys("Teste para manter");
            // escrever data
            driver.findElement(By.id("dueDate")).sendKeys("10/10/2126");
            // clicar em salvar
            driver.findElement(By.id("saveButton")).click();
            // validar mensagem de sucesso
            String message = driver.findElement(By.id("message")).getText();
            assertEquals("Sucess!", message);
        } finally {
            // fechar o navegador
            driver.quit();
        }
    }

    @Test
    public void naoDeveAdicionarTarefaComDataPassada() {
        WebDriver driver = acessarAplicacao();
        try {
            // clicar em adicionar todo
            driver.findElement(By.id("addTodo")).click();
            // escrever descrição
            driver.findElement(By.id("task")).sendKeys("Teste via selenium");
            // escrever data
            driver.findElement(By.id("dueDate")).sendKeys("10/10/2020");
            // clicar em salvar
            driver.findElement(By.id("saveButton")).click();
            // validar mensagem de sucesso
            String message = driver.findElement(By.id("message")).getText();
            assertEquals("Due date must not be in past", message);
        } finally {
            // fechar o navegador
            driver.quit();
        }
    }

    @Test
    public void deveRemoverTarefa() {
        WebDriver driver = acessarAplicacao();
        try {
            // clicar em adicionar todo
            driver.findElement(By.id("addTodo")).click();
            // escrever descrição
            driver.findElement(By.id("task")).sendKeys("Teste para remover");
            // escrever data
            driver.findElement(By.id("dueDate")).sendKeys("10/10/2126");
            // clicar em salvar
            driver.findElement(By.id("saveButton")).click();
            // validar que foi salva
            String message = driver.findElement(By.id("message")).getText();
            assertEquals("Sucess!", message);

            // contar quantos registros existem com esse titulo ANTES de remover
            int quantidadeAntes = driver.findElements(By.xpath("//td[text()='Teste para remover']")).size();

            // clicar no botao de remover da PRIMEIRA ocorrencia
            driver.findElement(By.xpath("//td[text()='Teste para remover']/..//a[@class='btn btn-outline-danger btn-sm']")).click();

            // validar que ficou um registro a menos
            int quantidadeDepois = driver.findElements(By.xpath("//td[text()='Teste para remover']")).size();
            assertEquals(quantidadeAntes - 1, quantidadeDepois);
        } finally {
            driver.quit();
        }
    }
}
