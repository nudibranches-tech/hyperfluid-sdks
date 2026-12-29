// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  InstantiateAlertRuleTemplateBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("alert_rule_templates.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"templates":[{"comparator":"lt","default_for_seconds":2147483647,"description":"sample","id":"sample","panel_id":"sample","resource_kind":"github_runner_pool","title":"sample"}]}',
  });
  await client.alertRuleTemplates.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates",
  ]);
});

test("alert_rule_templates.instantiate", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"channel_ids":["00000000-0000-0000-0000-000000000000"],"comparator":"gt","created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"for_seconds":2147483647,"id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","panel_id":"sample","resource_kind":"hf_key_value_cache","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.alertRuleTemplates.instantiate(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "template_id",
    InstantiateAlertRuleTemplateBodySerializer.parse(
      parseJson('{"resource_ref":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates/template_id/instantiate",
  ]);
});
