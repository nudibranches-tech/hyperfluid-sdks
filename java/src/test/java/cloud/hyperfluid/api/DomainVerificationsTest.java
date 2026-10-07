// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DomainVerificationsTest {

    @Test
    void listOrganizationDomains() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}]");
        mock.client
                .domainVerifications()
                .listOrganizationDomains(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains"),
                mock.requests);
    }

    @Test
    void createOrganizationDomain() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}");
        mock.client
                .domainVerifications()
                .createOrganizationDomain(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateDomainVerificationRequestBody.class,
                                "{\"apex\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationDomain() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}");
        mock.client
                .domainVerifications()
                .retrieveOrganizationDomain(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationDomain() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .domainVerifications()
                .deleteOrganizationDomain(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void rotateTokenOrganizationDomain() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}");
        mock.client
                .domainVerifications()
                .rotateTokenOrganizationDomain(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/rotate-token"),
                mock.requests);
    }

    @Test
    void verifyNowOrganizationDomain() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}");
        mock.client
                .domainVerifications()
                .verifyNowOrganizationDomain(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify-now"),
                mock.requests);
    }
}
