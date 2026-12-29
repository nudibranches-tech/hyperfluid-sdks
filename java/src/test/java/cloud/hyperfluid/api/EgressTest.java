// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class EgressTest {

    @Test
    void getOrganizationEgress() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"dropped_applied\":[\"sample\"],\"follows_platform\":true,\"items\":[{\"applied\":true,\"destination\":\"sample\",\"rule\":{},\"source\":\"platform\"}],\"list_missing\":true,\"offers\":[{\"applied\":false,\"platform_rule\":\"sample\",\"rules\":[{}]}],\"openings\":[{\"platform_rule\":\"sample\",\"required\":true,\"rules\":[{}],\"source\":\"storage_backend\"}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]},\"required\":[{\"platform_rule\":\"sample\",\"rules\":[{}]}]}");
        mock.client
                .egress()
                .getOrganizationEgress(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"),
                mock.requests);
    }

    @Test
    void setOrganizationEgress() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"dropped_applied\":[\"sample\"],\"follows_platform\":true,\"items\":[{\"applied\":true,\"destination\":\"sample\",\"rule\":{},\"source\":\"platform\"}],\"list_missing\":true,\"offers\":[{\"applied\":false,\"platform_rule\":\"sample\",\"rules\":[{}]}],\"openings\":[{\"platform_rule\":\"sample\",\"required\":true,\"rules\":[{}],\"source\":\"storage_backend\"}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]},\"required\":[{\"platform_rule\":\"sample\",\"rules\":[{}]}]}");
        mock.client
                .egress()
                .setOrganizationEgress(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetOrganizationEgressRequest.class,
                                "{\"follows_platform\":true}"));
        assertEquals(
                List.of("PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"),
                mock.requests);
    }

    @Test
    void retrieveExplain() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"destination\":\"sample\",\"verdict\":\"allowed\"}");
        mock.client
                .egress()
                .retrieveExplain(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/explain"),
                mock.requests);
    }

    @Test
    void retrieveMode() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"tenant_mode\":\"Audit\"}");
        mock.client
                .egress()
                .retrieveMode(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/mode"),
                mock.requests);
    }

    @Test
    void acceptOffer() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"dropped_applied\":[\"sample\"],\"follows_platform\":true,\"items\":[{\"applied\":true,\"destination\":\"sample\",\"rule\":{},\"source\":\"platform\"}],\"list_missing\":true,\"offers\":[{\"applied\":false,\"platform_rule\":\"sample\",\"rules\":[{}]}],\"openings\":[{\"platform_rule\":\"sample\",\"required\":true,\"rules\":[{}],\"source\":\"storage_backend\"}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]},\"required\":[{\"platform_rule\":\"sample\",\"rules\":[{}]}]}");
        mock.client
                .egress()
                .acceptOffer(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "platform_rule",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AcceptEgressOfferRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/offers/platform_rule/accept"),
                mock.requests);
    }

    @Test
    void getHarborEgress() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"follows_organization\":false,\"items\":[{\"applied\":false,\"destination\":\"sample\",\"rule\":{},\"source\":\"organization_entry\"}],\"list_missing\":false,\"lists\":[{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"expired\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}],\"not_covered\":[{\"rule\":{}}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]}}");
        mock.client
                .egress()
                .getHarborEgress(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"),
                mock.requests);
    }

    @Test
    void setHarborEgress() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"follows_organization\":false,\"items\":[{\"applied\":false,\"destination\":\"sample\",\"rule\":{},\"source\":\"organization_entry\"}],\"list_missing\":false,\"lists\":[{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"expired\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}],\"not_covered\":[{\"rule\":{}}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]}}");
        mock.client
                .egress()
                .setHarborEgress(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetHarborEgressRequest.class,
                                "{\"follows_organization\":true}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"),
                mock.requests);
    }

    @Test
    void listDropped() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"count\":-9007199254740993,\"destination\":\"sample\",\"kind\":\"sample\",\"last_seen\":\"sample\"}]");
        mock.client
                .egress()
                .listDropped(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/dropped"),
                mock.requests);
    }

    @Test
    void listManagers() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"display_name\":\"sample\",\"kind\":\"sample\"}]");
        mock.client
                .egress()
                .listManagers(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/managers"),
                mock.requests);
    }
}
