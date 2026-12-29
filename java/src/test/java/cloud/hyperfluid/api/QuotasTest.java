// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class QuotasTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"capacity\":[{\"current\":-9007199254740993,\"dimension\":\"gpu\",\"limit\":9007199254740993,\"percentage\":12345.6789012345,\"requested\":-9007199254740993,\"status\":\"exceeded\",\"unit\":\"sample\"}],\"profile\":{\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_default\":false,\"max_api_calls_daily\":9007199254740993,\"max_api_keys\":123456789,\"max_data_docks\":2147483647,\"max_flink_deployments\":2147483647,\"max_gpus\":123456789,\"max_harbors\":-2147483648,\"max_kafka_clients\":2147483647,\"max_kafka_gateway_ports\":-123456789,\"max_kafka_replications\":-2147483648,\"max_kafka_services\":123456789,\"max_llm_rpm\":2147483647,\"max_llm_tokens_monthly\":9007199254740993,\"max_llm_tpm\":9007199254740993,\"max_model_servings\":-123456789,\"max_nextflow_environments\":2147483647,\"max_pipeline_runs_monthly\":2147483647,\"max_pipelines\":-2147483648,\"max_ram_gb\":2147483647,\"max_red_team_runs_monthly\":123456789,\"max_service_accounts\":123456789,\"max_storage_gb\":2147483647,\"max_stream_connectors\":2147483647,\"max_users\":2147483647,\"max_vcpu\":123456789,\"max_virtual_machines\":-123456789,\"name\":\"sample\",\"slug\":\"sample\"},\"usage\":[{\"current\":9007199254740993,\"limit\":-9007199254740993,\"percentage\":-0.000123456789,\"resource_type\":\"data_dock\",\"status\":\"ok\"}]}");
        mock.client
                .quotas()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/quotas"),
                mock.requests);
    }

    @Test
    void listQuotaProfiles() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"profiles\":[{\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_default\":true,\"max_api_calls_daily\":9007199254740993,\"max_api_keys\":2147483647,\"max_data_docks\":-123456789,\"max_flink_deployments\":-2147483648,\"max_gpus\":-2147483648,\"max_harbors\":-2147483648,\"max_kafka_clients\":-2147483648,\"max_kafka_gateway_ports\":-2147483648,\"max_kafka_replications\":-2147483648,\"max_kafka_services\":-123456789,\"max_llm_rpm\":2147483647,\"max_llm_tokens_monthly\":9007199254740993,\"max_llm_tpm\":-9007199254740993,\"max_model_servings\":123456789,\"max_nextflow_environments\":-2147483648,\"max_pipeline_runs_monthly\":-2147483648,\"max_pipelines\":-123456789,\"max_ram_gb\":123456789,\"max_red_team_runs_monthly\":-123456789,\"max_service_accounts\":2147483647,\"max_storage_gb\":2147483647,\"max_stream_connectors\":2147483647,\"max_users\":-2147483648,\"max_vcpu\":123456789,\"max_virtual_machines\":2147483647,\"name\":\"sample\",\"slug\":\"sample\"}]}");
        mock.client.quotas().listQuotaProfiles();
        assertEquals(List.of("GET /api/v1/quota-profiles"), mock.requests);
    }
}
