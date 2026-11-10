// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AlertRuleBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("alert_rules.rules.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.alertRules.rules.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules",
  ]);
});

test("alert_rules.rules.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.alertRules.rules.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AlertRuleBodySerializer.parse(
      parseJson(
        '{"comparator":"lt","panel_id":"sample","resource_kind":"postgres","resource_name":"sample","resource_ref":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules",
  ]);
});

test("alert_rules.rules.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.alertRules.rules.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AlertRuleBodySerializer.parse(
      parseJson(
        '{"comparator":"lt","panel_id":"sample","resource_kind":"postgres","resource_name":"sample","resource_ref":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("alert_rules.rules.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.alertRules.rules.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
