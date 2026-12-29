// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  RestoreFlinkHfDeploymentRequestSerializer,
  TriggerFlinkHfSavepointRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("flink_savepoints.restore_flink_deployment", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}',
  });
  await client.flinkSavepoints.restoreFlinkDeployment(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RestoreFlinkHfDeploymentRequestSerializer.parse(
      parseJson('{"savepoint_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore",
  ]);
});

test("flink_savepoints.list_flink_deployment_savepoints", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","deployment_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","trigger":"upgrade","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.flinkSavepoints.listFlinkDeploymentSavepoints(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/savepoints",
  ]);
});

test("flink_savepoints.create_flink_deployment_savepoint", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","deployment_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","trigger":"manual","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.flinkSavepoints.createFlinkDeploymentSavepoint(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    TriggerFlinkHfSavepointRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/savepoints",
  ]);
});

test("flink_savepoints.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.flinkSavepoints.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/flink-savepoints/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
