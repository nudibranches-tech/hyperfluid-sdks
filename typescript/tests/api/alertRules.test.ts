// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("alert_rules.list_organization_alerting_alertable_panels", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"panel_id":"sample","resource_kind":"postgres","title":"sample","unit":"count"}]',
  });
  await client.alertRules.listOrganizationAlertingAlertablePanels(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/alertable-panels",
  ]);
});
