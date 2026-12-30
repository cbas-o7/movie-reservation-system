package mx.com.movies.reservation_system;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * Comparte un único contenedor de PostgreSQL entre toda la suite de pruebas
 * (patrón Singleton Container) dentro de la misma JVM.
 *
 * <p>Por que asi: Spring guarda en cache contextos separados para
 * {@code @SpringBootTest} y {@code @DataJpaTest}. Sin el bloque {@code static},
 * cada contexto levantaria su propio contenedor y correría Flyway desde cero,
 * haciendo muy lentas las pruebas.
 *
 * <p>Es {@code public} para poder usar {@code @Import(TestcontainersConfiguration.class)}
 * desde subpaquetes (por ejemplo, {@code repository} o {@code controller}).
 *
 * <p>Cuidado: {@code @DataJpaTest} hace rollback automatico, pero si una prueba
 * {@code @SpringBootTest} hace commit real, debe limpiar sus datos para no
 * contaminar al resto de la suite.
 */
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

	private static final PostgreSQLContainer postgresContainer;

	static {
		// Arranca aquí una sola vez para reutilizarse durante todo mvn verify.
		postgresContainer = new PostgreSQLContainer(DockerImageName.parse("postgres:16-alpine"));
		postgresContainer.start();
	}

	/**
	 * Expone el contenedor ya encendido al contexto de Spring.
	 *
	 * <ul>
	 *   <li>{@code @ServiceConnection}: inyecta automaticamente URL, usuario y contraseña
	 *       del contenedor en Spring Boot </li>
	 *   <li>{@code destroyMethod = ""}: impide que Spring apague el contenedor si un
	 *       contexto se cierra antes de tiempo; Testcontainers lo limpia al cerrar la JVM.</li>
	 * </ul>
	 */
	@Bean(destroyMethod = "")
	@ServiceConnection
	PostgreSQLContainer postgresContainer() {
		return postgresContainer;
	}

}
