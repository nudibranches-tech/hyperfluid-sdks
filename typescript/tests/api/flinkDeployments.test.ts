// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateFlinkHfDeploymentRequestSerializer,
  FlinkDeploymentActionRequestSerializer,
  CreateFlinkHfDeploymentRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("flink_deployments.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}',
  });
  await client.flinkDeployments.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("flink_deployments.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.flinkDeployments.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("flink_deployments.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}',
  });
  await client.flinkDeployments.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateFlinkHfDeploymentRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("flink_deployments.create_action", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}',
  });
  await client.flinkDeployments.createAction(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    FlinkDeploymentActionRequestSerializer.parse(
      parseJson('{"action":"upgrade_version"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/actions",
  ]);
});

test("flink_deployments.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"session","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2024-03-15T10:30:45.123+02:00","vcpu_millis":9007199254740993}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.flinkDeployments.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/flink-deployments",
  ]);
});

test("flink_deployments.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}',
  });
  await client.flinkDeployments.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateFlinkHfDeploymentRequestSerializer.parse(
      parseJson(
        '{"job_manager":{"cpu":"sample","memory":"sample"},"mode":"session","task_manager":{"cpu":"sample","memory":"sample"},"name":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/flink-deployments",
  ]);
});
