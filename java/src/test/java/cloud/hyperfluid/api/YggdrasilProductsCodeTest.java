// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilProductsCodeTest {

    @Test
    void retrieveTree() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"files\":[{\"path\":\"sample\",\"size\":-9007199254740993}],\"rev\":\"sample\",\"root\":\"sample\",\"sha\":\"sample\"}");
        mock.client
                .yggdrasil()
                .products()
                .code()
                .retrieveTree(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/tree"),
                mock.requests);
    }
}
