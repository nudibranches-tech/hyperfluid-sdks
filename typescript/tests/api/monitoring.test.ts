// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CustomMetricsQueryRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("monitoring.list_ai_agent_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listAiAgentMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.list_airflow_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listAirflowLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.list_bifrost_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"events":[{"ts":"sample"}],"range":"6h","start":-9007199254740993}',
  });
  await client.monitoring.listBifrostEvents("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/events",
  ]);
});

test("monitoring.retrieve_bifrost_overview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"distinct_principals":-9007199254740993,"distinct_tables":9007199254740993,"end":-9007199254740993,"error_rate":-0.000123456789,"range":"6h","start":-9007199254740993,"total_queries":-9007199254740993}',
  });
  await client.monitoring.retrieveBifrostOverview("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/overview",
  ]);
});

test("monitoring.list_compute_dock_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listComputeDockLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.list_compute_dock_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listComputeDockMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.list_container_app_custom_metrics_names", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"names":["sample"],"range":"sample","resource_id":"sample"}',
  });
  await client.monitoring.listContainerAppCustomMetricsNames(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/names",
  ]);
});

test("monitoring.custom_metrics_query_container_app", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"range":"sample","resource_id":"sample","series":[{"label":"sample","labels":{"alpha":"sample"},"points":[{"ts":9007199254740993}]}],"start":-9007199254740993,"step_seconds":9007199254740993,"truncated":false}',
  });
  await client.monitoring.customMetricsQueryContainerApp(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CustomMetricsQueryRequestSerializer.parse(
      parseJson('{"query":"sample","range":"6h"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/query",
  ]);
});

test("monitoring.list_container_app_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listContainerAppLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.list_container_app_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listContainerAppMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.list_container_app_volumes", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"resource_id":"sample","volumes":[{"claim_name":"sample","mount_path":"sample","name":"sample","size":"sample"}]}',
  });
  await client.monitoring.listContainerAppVolumes(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes",
  ]);
});

test("monitoring.list_data_dock_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listDataDockLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.list_data_dock_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listDataDockMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.list_dev_workstation_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listDevWorkstationLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.list_dev_workstation_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listDevWorkstationMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.retrieve_dev_workstation_setup_report", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"outcome":"succeeded","output_truncated":false,"script_output":["sample"]}',
  });
  await client.monitoring.retrieveDevWorkstationSetupReport(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/setup-report",
  ]);
});

test("monitoring.list_harbor_github_runner_egress_flows", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"flows":[{"count":-9007199254740993,"destination":"sample","kind":"identity","last_seen":"2024-03-15T10:30:45.123+02:00","verdict":"forwarded"}],"resource_id":"sample","resource_type":"sample","window_secs":9007199254740993}',
  });
  await client.monitoring.listHarborGithubRunnerEgressFlows(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/egress-flows",
  ]);
});

test("monitoring.list_harbor_github_runner_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listHarborGithubRunnerLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/logs",
  ]);
});

test("monitoring.list_harbor_github_runner_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listHarborGithubRunnerMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/metrics",
  ]);
});

test("monitoring.list_hf_key_value_cach_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listHfKeyValueCachLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.list_hf_key_value_cach_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listHfKeyValueCachMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.list_kafka_service_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listKafkaServiceLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.list_kafka_service_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listKafkaServiceMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listLogs("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/logs",
  ]);
});

test("monitoring.list_managed_postgresql_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listManagedPostgresqlLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.list_managed_postgresql_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listManagedPostgresqlMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.list_model_serving_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listModelServingLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/model-servings/name/logs",
  ]);
});

test("monitoring.list_model_serving_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.listModelServingMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/model-servings/name/metrics",
  ]);
});

test("monitoring.list_nextflow_run_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.monitoring.listNextflowRunLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.retrieve_overview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.retrieveOverview("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/overview",
  ]);
});
