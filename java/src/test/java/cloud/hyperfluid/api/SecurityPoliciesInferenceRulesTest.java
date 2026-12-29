// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SecurityPoliciesInferenceRulesTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"known_certifications\":[\"sample\"],\"platform_certifications\":[\"sample\"],\"rules\":[{\"default_value\":{\"type\":\"bool\",\"value\":false},\"own_value\":{\"type\":\"bool\",\"value\":true},\"platform_scoped\":true,\"policy\":\"container_apps_git_auto_sync\",\"requires\":[\"crd_docs\"],\"source\":\"organization\",\"value\":{\"type\":\"bool\",\"value\":false}}],\"tag_requirements\":[{\"certifications\":[\"sample\"],\"tag\":\"sample\"}]}");
        mock.client
                .securityPolicies()
                .inferenceRules()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"known_certifications\":[\"sample\"],\"platform_certifications\":[\"sample\"],\"rules\":[{\"default_value\":{\"type\":\"bool\",\"value\":false},\"own_value\":{\"type\":\"bool\",\"value\":true},\"platform_scoped\":true,\"policy\":\"container_apps_git_auto_sync\",\"requires\":[\"crd_docs\"],\"source\":\"organization\",\"value\":{\"type\":\"bool\",\"value\":false}}],\"tag_requirements\":[{\"certifications\":[\"sample\"],\"tag\":\"sample\"}]}");
        mock.client
                .securityPolicies()
                .inferenceRules()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetInferenceRulesBody.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules"),
                mock.requests);
    }
}
