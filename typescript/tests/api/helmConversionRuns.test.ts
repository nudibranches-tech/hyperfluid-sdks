// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, StartHelmConversionRunRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("helm_conversion.runs.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}]',
  });
  await client.helmConversion.runs.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs",
  ]);
});

test("helm_conversion.runs.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}',
  });
  await client.helmConversion.runs.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    StartHelmConversionRunRequestSerializer.parse(
      parseJson(
        '{"chart_path":"sample","engine":"claudeCode","repository_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs",
  ]);
});

test("helm_conversion.runs.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}',
  });
  await client.helmConversion.runs.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("helm_conversion.runs.cancel", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}',
  });
  await client.helmConversion.runs.cancel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
  ]);
});

test("helm_conversion.runs.download", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  assert.equal(
    await (
      await client.helmConversion.runs.download(
        "3fa85f64-5717-4562-b3fc-2c963f66afa6",
        "3fa85f64-5717-4562-b3fc-2c963f66afa6",
        "3fa85f64-5717-4562-b3fc-2c963f66afa6"
      )
    ).text(),
    "sample"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/download",
  ]);
});

test("helm_conversion.runs.list_files", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"content":"sample","path":"sample","sha256":"sample"}]',
  });
  await client.helmConversion.runs.listFiles(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/files",
  ]);
});
