// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FakerGetFieldTypesTest {

    @Test
    void listDataContainersFakerFieldTypes() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"category\":\"sample\",\"description\":\"sample\",\"field_type\":\"sample\",\"name\":\"sample\"}],\"templates\":[{\"fields\":[{\"field_type\":\"sample\",\"name\":\"sample\",\"type_name\":\"sample\"}],\"name\":\"sample\"}]}");
        mock.client.fakerGetFieldTypes().listDataContainersFakerFieldTypes();
        assertEquals(List.of("GET /api/v1/data-containers/faker/field-types"), mock.requests);
    }
}
