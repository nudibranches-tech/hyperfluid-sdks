// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateNextflowCrdRequestBodySerializer,
  PatchNextflowCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("nextflow.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"accepts_runs":false,"created_at":"2024-03-15T10:30:45.123+02:00","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","run_counts":{"active":-9007199254740993,"total":-9007199254740993},"slug":"sample","status":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.nextflow.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows",
  ]);
});

test("nextflow.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"accepts_runs":false,"created_at":"2024-03-15T10:30:45.123+02:00","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","run_counts":{"active":-9007199254740993,"total":-9007199254740993},"slug":"sample","status":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.nextflow.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateNextflowCrdRequestBodySerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/crd",
  ]);
});

test("nextflow.list_defaults", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"head_cpu":"sample","head_memory":"sample","max_buckets":-2147483648,"max_config_bytes":123456789,"max_params_bytes":-2147483648,"max_run_name_len":2147483647,"nextflow_version":"sample","run_timeout_minutes":123456789,"task_cpu":"sample","task_max_pods":2147483647,"task_memory":"sample","work_volume_size":"sample"}',
  });
  await client.nextflow.listDefaults(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/defaults",
  ]);
});

test("nextflow.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"accepts_runs":false,"created_at":"2024-03-15T10:30:45.123+02:00","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","run_counts":{"active":-9007199254740993,"total":-9007199254740993},"slug":"sample","status":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.nextflow.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("nextflow.retrieve_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"buckets":["sample"],"config":"sample","status":{"granted_buckets":["sample"],"phase":"sample","spec_observed":true,"unresolved_allowlists":["sample"]}}',
  });
  await client.nextflow.retrieveCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("nextflow.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.nextflow.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("nextflow.update_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.nextflow.updateCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchNextflowCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});
