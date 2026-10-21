// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("alerting_settings.list_organization_alerting_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"fired_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resource_id":"sample","resource_name":"sample","severity":"sample","signal":"sample","status":"sample","value_pct":0.1}]',
  });
  await client.alertingSettings.listOrganizationAlertingEvents(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/events",
  ]);
});
