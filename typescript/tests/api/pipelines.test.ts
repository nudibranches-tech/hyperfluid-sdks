// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  TestImapConnectionRequestSerializer,
  UpdatePipelineRequestSerializer,
  UpdatePipelineConfigRequestSerializer,
  UpdateRefRequestSerializer,
  CreatePipelineRequestV2Serializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("pipelines.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":true,"type":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.pipelines.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines",
  ]);
});

test("pipelines.get_pipelines_stats", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"active":-9007199254740993,"by_type":[{"count":-9007199254740993,"type":"sample"}],"recent":[{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","org_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":false,"suspended":false,"type":"sample"}],"suspended":9007199254740993,"total":-9007199254740993}',
  });
  await client.pipelines.getPipelinesStats("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/stats",
  ]);
});

test("pipelines.test_imap_connection", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"message":"sample","success":true}',
  });
  await client.pipelines.testImapConnection(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    TestImapConnectionRequestSerializer.parse(
      parseJson(
        '{"folder":"sample","host":"sample","port":2147483647,"username":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/test-imap-connection",
  ]);
});

test("pipelines.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","groups":[{"fields":[{"copyable":false,"label":"sample","sensitive":false,"value":"sample"}],"title":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","schedule":"sample","status":true,"suspended":false,"type":"sample"}',
  });
  await client.pipelines.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("pipelines.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.pipelines.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("pipelines.update", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.pipelines.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdatePipelineRequestSerializer.parse(parseJson('{"suspend":true}'))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("pipelines.update_config", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.pipelines.updateConfig(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdatePipelineConfigRequestSerializer.parse(
      parseJson(
        '{"type":"share_point","bucket_name":"sample","source":{"client_id":"sample","site_url":"sample","tenant_id":"sample"}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/config",
  ]);
});

test("pipelines.refresh_credentials", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"pipeline_id":"00000000-0000-0000-0000-000000000000","refreshed_at":"2024-03-15T10:30:45.123+02:00","sources":["sample"]}',
  });
  await client.pipelines.refreshCredentials(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refresh-credentials",
  ]);
});

test("pipelines.count_pipeline_refs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.pipelines.countPipelineRefs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refs",
  ]);
});

test("pipelines.resume", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.pipelines.resume(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/resume",
  ]);
});

test("pipelines.list_runs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"runs":[{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.pipelines.listRuns(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs",
  ]);
});

test("pipelines.retrieve_run", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"run":{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}}',
  });
  await client.pipelines.retrieveRun(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("pipelines.list_run_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.pipelines.listRunLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("pipelines.get_pipeline_stats", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"completed_runs":-9007199254740993,"failed_runs":9007199254740993,"total_failures":9007199254740993,"total_runs":-9007199254740993}',
  });
  await client.pipelines.getPipelineStats(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats",
  ]);
});

test("pipelines.suspend", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.pipelines.suspend(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/suspend",
  ]);
});

test("pipelines.trigger", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.pipelines.trigger(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/trigger",
  ]);
});

test("pipelines.list_refs_list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"attempts":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","key":"sample","pipeline_checksum":"sample","pipeline_id":"00000000-0000-0000-0000-000000000000","status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.pipelines.listRefsList();
  assert.deepEqual(requests, ["GET /api/v1/refs/list"]);
});

test("pipelines.update_ref", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attempts":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","key":"sample","pipeline_checksum":"sample","pipeline_id":"00000000-0000-0000-0000-000000000000","status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.pipelines.updateRef(
    "key",
    UpdateRefRequestSerializer.parse(
      parseJson(
        '{"attempts":-9007199254740993,"key":"sample","pipeline_checksum":"sample","pipeline_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"skipped"}'
      )
    )
  );
  assert.deepEqual(requests, ["PUT /api/v1/refs/key"]);
});

test("pipelines.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":false,"type":"sample"}',
  });
  await client.pipelines.create(
    CreatePipelineRequestV2Serializer.parse(
      parseJson(
        '{"type":"file_sorter","classification":{"labels":[{"type":"static","description":"sample","id":"sample"}],"model_name":"sample"},"destination":{},"metadata_storage":{"data_container_id":"00000000-0000-0000-0000-000000000000","schema_name":"sample","table_name":"sample"},"pipeline":{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_slug":"sample"},"routing":{},"source":{"type":"data_container","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/v2/pipelines"]);
});
