// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilBuildsTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"build\":{\"commit_sha\":\"sample\",\"covered_shas\":[\"sample\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"digests\":{\"alpha\":\"sample\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"product_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"waiting\",\"tests\":[{\"name\":\"sample\",\"state\":\"passed\"}]},\"issues\":[\"sample\"],\"items\":[{\"id\":\"sample\",\"key\":\"sample\",\"kind\":\"entity\",\"title\":\"sample\"}],\"log_sections\":[{\"line\":2147483647,\"lines\":-123456789,\"step\":\"image\"}]}");
        mock.client
                .yggdrasil()
                .builds()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void capture() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"findings\":-2147483648,\"mode\":\"screens\",\"not_captured\":-2147483648,\"renders\":2147483647,\"requested_at\":\"2024-03-15T10:30:45.123+02:00\",\"screens\":-2147483648,\"status\":\"failed\"}");
        mock.client
                .yggdrasil()
                .builds()
                .capture(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/capture"),
                mock.requests);
    }

    @Test
    void retrieveLog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"build_id\":\"00000000-0000-0000-0000-000000000000\",\"from\":123456789,\"lines\":[\"sample\"],\"sections\":[{\"line\":-2147483648,\"lines\":-2147483648,\"step\":\"image\"}],\"to\":-2147483648,\"total\":2147483647}");
        mock.client
                .yggdrasil()
                .builds()
                .retrieveLog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/log"),
                mock.requests);
    }

    @Test
    void retrieveRender() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        assertEquals(
                "sample",
                new String(
                        mock.client
                                .yggdrasil()
                                .builds()
                                .retrieveRender(
                                        java.util.UUID.fromString(
                                                "3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                        java.util.UUID.fromString(
                                                "3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                        java.util.UUID.fromString(
                                                "3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                        "screen",
                                        "state",
                                        "file")
                                .bytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/renders/screen/state/file"),
                mock.requests);
    }
}
