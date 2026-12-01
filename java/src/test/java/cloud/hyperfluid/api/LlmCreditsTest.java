// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class LlmCreditsTest {

    @Test
    void listOrganizationSapienceCredits() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"balance_micro_credits\":-9007199254740993,\"lifetime_granted_micro_credits\":9007199254740993,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .llmCredits()
                .listOrganizationSapienceCredits(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationSapienceCreditsByModel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"models\":[{\"calls\":-9007199254740993,\"model_id\":\"sample\",\"spent_micro_credits\":9007199254740993}]}");
        mock.client
                .llmCredits()
                .retrieveOrganizationSapienceCreditsByModel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/by-model"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationSapienceCreditsLedger() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"lines\":[{\"amount_micro_credits\":-9007199254740993,\"balance_after_micro_credits\":9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\"}],\"total\":9007199254740993}");
        mock.client
                .llmCredits()
                .retrieveOrganizationSapienceCreditsLedger(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/ledger"),
                mock.requests);
    }
}
