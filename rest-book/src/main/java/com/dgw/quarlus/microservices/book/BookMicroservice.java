package com.dgw.quarlus.microservices.book;

import org.eclipse.microprofile.openapi.annotations.ExternalDocumentation;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.ws.rs.ApplicationPath;


@ApplicationPath("/")
@OpenAPIDefinition(
  info = @Info(title = "Book API",
    description = "Creates books",
    version = "1.0",
    contact = @Contact(name = "Guaracy Mendes", url = "https://linkedin.com/in/guaracy")),
  externalDocs = @ExternalDocumentation(url = "https://github.com/LeptOn30", description = "My Portfolio"),
  tags = {
    @Tag(name = "api", description = "Public API that can be used by anybody"),
    @Tag(name = "numbers", description = "Anybody interested in numbers")
  }
)

public class BookMicroservice /* extends Application */ {
}