// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilProductsEnvironmentsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}]");
        mock.client
                .yggdrasil()
                .products()
                .environments()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments"),
                mock.requests);
    }

    @Test
    void listHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"pin\":{\"action\":\"return\",\"at\":\"2023-12-31T23:59:59.999-05:30\",\"environment\":\"staging\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"release_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}}]");
        mock.client
                .yggdrasil()
                .products()
                .environments()
                .listHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/history"),
                mock.requests);
    }

    @Test
    void updateSecret() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .yggdrasil()
                .products()
                .environments()
                .updateSecret(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        cloud.hyperfluid.models.SecretEnvironment.of("staging"),
                        "resource_id",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetSecretValueRequest.class,
                                "{\"value\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/secrets/resource_id"),
                mock.requests);
    }

    @Test
    void dataDelete() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}");
        mock.client
                .yggdrasil()
                .products()
                .environments()
                .dataDelete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        cloud.hyperfluid.models.EnvironmentKind.of("staging"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ConfirmRequest.class,
                                "{\"confirm\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/data/delete"),
                mock.requests);
    }

    @Test
    void decommission() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}");
        mock.client
                .yggdrasil()
                .products()
                .environments()
                .decommission(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        cloud.hyperfluid.models.EnvironmentKind.of("staging"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ConfirmRequest.class,
                                "{\"confirm\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/decommission"),
                mock.requests);
    }

    @Test
    void pin() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}");
        mock.client
                .yggdrasil()
                .products()
                .environments()
                .pin(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        cloud.hyperfluid.models.EnvironmentKind.of("staging"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PinRequest.class,
                                "{\"release_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/pin"),
                mock.requests);
    }
}
