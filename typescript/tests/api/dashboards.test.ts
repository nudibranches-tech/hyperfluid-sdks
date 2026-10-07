// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateDashboardRequestSerializer,
  CopilotGenerateRequestSerializer,
  UpdateDashboardRequestSerializer,
  DuplicateDashboardRequestSerializer,
  TransferDashboardRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dashboards.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","status":"draft","updated_at":"2023-12-31T23:59:59.999-05:30","widget_count":9007199254740993}]',
  });
  await client.dashboards.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards",
  ]);
});

test("dashboards.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
  });
  await client.dashboards.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateDashboardRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards",
  ]);
});

test("dashboards.copilot", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"model":"sample","widgets":[{"chart":{"chart_type":"table"},"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample","title":"sample"}]}',
  });
  await client.dashboards.copilot(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CopilotGenerateRequestSerializer.parse(
      parseJson('{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/copilot",
  ]);
});

test("dashboards.list_trash", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","status":"draft","updated_at":"2023-12-31T23:59:59.999-05:30","widget_count":9007199254740993}]',
  });
  await client.dashboards.listTrash("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/trash",
  ]);
});

test("dashboards.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
  });
  await client.dashboards.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dashboards.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
  });
  await client.dashboards.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDashboardRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dashboards.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.dashboards.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dashboards.duplicate", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
  });
  await client.dashboards.duplicate(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DuplicateDashboardRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/duplicate",
  ]);
});

test("dashboards.check_health", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"ok":true,"title":"sample","widget_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]',
  });
  await client.dashboards.checkHealth(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/health",
  ]);
});

test("dashboards.restore", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
  });
  await client.dashboards.restore(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore",
  ]);
});

test("dashboards.transfer", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
  });
  await client.dashboards.transfer(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    TransferDashboardRequestSerializer.parse(
      parseJson('{"new_owner_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/transfer",
  ]);
});

test("dashboards.list_versions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","version_no":123456789,"widget_count":-9007199254740993}]',
  });
  await client.dashboards.listVersions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions",
  ]);
});

test("dashboards.restore_version", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
  });
  await client.dashboards.restoreVersion(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    1
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions/1/restore",
  ]);
});
