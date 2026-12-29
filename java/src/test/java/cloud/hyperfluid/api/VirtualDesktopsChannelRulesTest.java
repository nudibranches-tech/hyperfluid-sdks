// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class VirtualDesktopsChannelRulesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ceiling\":{\"clipboard_max_bytes\":-9007199254740993,\"families\":[{\"allowed\":false,\"family\":\"display\"}],\"file_max_bytes\":9007199254740993},\"effective\":{\"clipboard_max_bytes\":-9007199254740993,\"file_max_bytes\":-9007199254740993,\"rights\":[\"drive_to_host\"]},\"revision\":-9007199254740993,\"rule\":{\"limits\":{},\"rights\":[\"file_from_host\"]}}");
        mock.client
                .virtualDesktops()
                .channelRules()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ceiling\":{\"clipboard_max_bytes\":-9007199254740993,\"families\":[{\"allowed\":false,\"family\":\"display\"}],\"file_max_bytes\":9007199254740993},\"effective\":{\"clipboard_max_bytes\":-9007199254740993,\"file_max_bytes\":-9007199254740993,\"rights\":[\"drive_to_host\"]},\"revision\":-9007199254740993,\"rule\":{\"limits\":{},\"rights\":[\"file_from_host\"]}}");
        mock.client
                .virtualDesktops()
                .channelRules()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PutVirtualDesktopChannelRulesBody.class,
                                "{\"revision\":9007199254740993,\"rights\":[\"clipboard_from_host\"]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules"),
                mock.requests);
    }
}
