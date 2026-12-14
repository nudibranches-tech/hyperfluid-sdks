// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilChangesDescribeTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"assistant\":{\"state\":\"reading\"},\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"counts\":{\"dropped\":123456789,\"from_files\":-2147483648,\"kept\":123456789,\"proposed\":-123456789},\"crawl\":{\"state\":\"captured\"},\"rows\":[{\"area\":\"interfaces\",\"by_ai\":false,\"id\":\"sample\",\"origin\":{\"source\":\"assistant\"},\"proposal\":{\"type\":\"item\",\"edit\":{\"capability\":\"sample\",\"kind\":\"journey\",\"op\":\"modify\"}},\"status\":\"dropped\",\"title\":\"sample\"}]}");
        mock.client
                .yggdrasil()
                .changes()
                .describe()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe"),
                mock.requests);
    }

    @Test
    void assistant() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"assistant\":{\"state\":\"reading\"},\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"counts\":{\"dropped\":123456789,\"from_files\":-2147483648,\"kept\":123456789,\"proposed\":-123456789},\"crawl\":{\"state\":\"captured\"},\"rows\":[{\"area\":\"interfaces\",\"by_ai\":false,\"id\":\"sample\",\"origin\":{\"source\":\"assistant\"},\"proposal\":{\"type\":\"item\",\"edit\":{\"capability\":\"sample\",\"kind\":\"journey\",\"op\":\"modify\"}},\"status\":\"dropped\",\"title\":\"sample\"}]}");
        mock.client
                .yggdrasil()
                .changes()
                .describe()
                .assistant(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/assistant"),
                mock.requests);
    }

    @Test
    void drop() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"assistant\":{\"state\":\"reading\"},\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"counts\":{\"dropped\":123456789,\"from_files\":-2147483648,\"kept\":123456789,\"proposed\":-123456789},\"crawl\":{\"state\":\"captured\"},\"rows\":[{\"area\":\"interfaces\",\"by_ai\":false,\"id\":\"sample\",\"origin\":{\"source\":\"assistant\"},\"proposal\":{\"type\":\"item\",\"edit\":{\"capability\":\"sample\",\"kind\":\"journey\",\"op\":\"modify\"}},\"status\":\"dropped\",\"title\":\"sample\"}]}");
        mock.client
                .yggdrasil()
                .changes()
                .describe()
                .drop(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DropDescribeRequest.class,
                                "{\"ids\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/drop"),
                mock.requests);
    }

    @Test
    void keep() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"assistant\":{\"state\":\"reading\"},\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"counts\":{\"dropped\":123456789,\"from_files\":-2147483648,\"kept\":123456789,\"proposed\":-123456789},\"crawl\":{\"state\":\"captured\"},\"rows\":[{\"area\":\"interfaces\",\"by_ai\":false,\"id\":\"sample\",\"origin\":{\"source\":\"assistant\"},\"proposal\":{\"type\":\"item\",\"edit\":{\"capability\":\"sample\",\"kind\":\"journey\",\"op\":\"modify\"}},\"status\":\"dropped\",\"title\":\"sample\"}]}");
        mock.client
                .yggdrasil()
                .changes()
                .describe()
                .keep(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.KeepDescribeRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/keep"),
                mock.requests);
    }
}
