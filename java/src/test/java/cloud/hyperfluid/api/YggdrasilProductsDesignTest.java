// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilProductsDesignTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"checks\":[{\"check\":\"sample\",\"findings\":-123456789,\"ran\":false}],\"features\":[{\"name\":\"sample\"}],\"issues\":[\"sample\"],\"languages\":[\"sample\"],\"roles\":[{\"id\":\"sample\",\"name\":\"sample\"}],\"screens\":[{\"components\":[{\"marker\":\"sample\",\"name\":\"sample\",\"origin\":\"custom\"}],\"failed\":-123456789,\"findings\":2147483647,\"id\":\"sample\",\"journeys\":[{\"journey\":\"sample\",\"step\":-2147483648,\"title\":\"sample\"}],\"key\":\"sample\",\"purpose\":\"sample\",\"roles\":[\"sample\"],\"serves\":[\"sample\"],\"states\":[{\"findings\":[{\"check\":\"sample\",\"message\":\"sample\",\"width\":123456789}],\"renders\":[{\"width\":2147483647}],\"state\":\"sample\"}],\"title\":\"sample\",\"widths\":[-2147483648]}],\"source\":{\"commit_sha\":\"sample\",\"places\":[\"preview\"],\"version\":2147483647},\"sources\":[{\"places\":[\"staging\"],\"version\":-2147483648}],\"translations\":[{\"language\":\"sample\",\"screens\":[\"sample\"]}]}");
        mock.client
                .yggdrasil()
                .products()
                .design()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design"),
                mock.requests);
    }

    @Test
    void upgrade() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"change\":{\"id\":\"00000000-0000-0000-0000-000000000000\",\"number\":-2147483648},\"from\":\"sample\",\"run_id\":\"00000000-0000-0000-0000-000000000000\",\"to\":\"sample\"}");
        mock.client
                .yggdrasil()
                .products()
                .design()
                .upgrade(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DesignUpgradeRequest.class,
                                "{\"target\":\"template\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design/upgrade"),
                mock.requests);
    }
}
