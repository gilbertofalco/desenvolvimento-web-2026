package com.app;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AuthApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void loginPageIsPublic() throws Exception {
		mockMvc.perform(get("/login"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Acesso ao Sistema")))
				.andExpect(unauthenticated());
	}

	@Test
	void homeRequiresAuthentication() throws Exception {
		mockMvc.perform(get("/home"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/login"))
				.andExpect(unauthenticated());
	}

	@Test
	void validCredentialsOpenHomePage() throws Exception {
		mockMvc.perform(post("/login")
						.param("username", "aluno")
						.param("password", "123")
						.with(csrf()))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/home"))
				.andExpect(authenticated().withUsername("aluno"));
	}

	@Test
	void homeRendersLogoutFormForAuthenticatedUser() throws Exception {
		mockMvc.perform(get("/home").with(user("aluno")))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Voce esta logado!")))
				.andExpect(content().string(containsString("action=\"/logout\"")));
	}

	@Test
	void logoutReturnsToLoginPage() throws Exception {
		mockMvc.perform(post("/logout")
						.with(user("aluno"))
						.with(csrf()))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/login?logout"))
				.andExpect(unauthenticated());
	}

}
