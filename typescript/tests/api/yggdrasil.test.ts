// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateTaskRequestSerializer,
  SaveProductDraftRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.wake_app", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"awake":false}',
  });
  await client.yggdrasil.wakeApp(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake",
  ]);
});

test("yggdrasil.retrieve_home", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_change_settings":false,"can_create_team":true,"nodes":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"products":[{"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":123456789,"not_tested":-2147483648,"passing":-2147483648,"rules_not_covered":-2147483648},"id":"00000000-0000-0000-0000-000000000000","name":"sample","needs_owner":true,"open_work":-123456789,"slug":"sample"}],"settings":{"preset":"organisation"},"suggest_solo":true,"teams":[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample"}]}',
  });
  await client.yggdrasil.retrieveHome(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/home",
  ]);
});

test("yggdrasil.retrieve_inbox", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"kind":"sign_off","mine":true,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","product_name":"sample","step":"stage","who":[{"kind":"group"}]}],"next":[{"kind":"failing","mine":true,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","product_name":"sample","step":"update_plan","who":[{"kind":"ai"}]}],"unread":[{"product_id":"00000000-0000-0000-0000-000000000000","product_name":"sample"}]}',
  });
  await client.yggdrasil.retrieveInbox(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/inbox",
  ]);
});

test("yggdrasil.update_plan_task", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"retype_field"}],"edges":[{"from":"sample","op":"add","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"add"}],"layers":["code"],"node":"sample"}],"v":-2147483648},"hash":"sample","invariants":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}],"notes":[{"about":["sample"],"id":"sample","source":"ai","text":"sample"}],"plan_id":"00000000-0000-0000-0000-000000000000","revision":123456789,"scope":"cross_boundary","source":"ai","stale":false,"tasks":[{"executor":{"kind":"human"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key":"sample","status":"cancelled"}]}',
  });
  await client.yggdrasil.updatePlanTask(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateTaskRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/plan-tasks/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.retrieve_portfolio", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"apps":[{"changing":false,"health":{"state":"down"},"model_purposes":["sample"],"name":"sample","product_id":"00000000-0000-0000-0000-000000000000","slug":"sample","unread":false,"uses":["model"]}],"counts":{"changing":-123456789,"in_use":-123456789,"waiting_approval":-123456789}}',
  });
  await client.yggdrasil.retrievePortfolio(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/portfolio",
  ]);
});

test("yggdrasil.retrieve_product_draft", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.yggdrasil.retrieveProductDraft(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft",
  ]);
});

test("yggdrasil.update_product_draft", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","form":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"id":"00000000-0000-0000-0000-000000000000","name":"sample","saved_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.yggdrasil.updateProductDraft(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SaveProductDraftRequestSerializer.parse(
      parseJson(
        '{"form":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft",
  ]);
});

test("yggdrasil.delete_product_draft", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.yggdrasil.deleteProductDraft(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft",
  ]);
});

test("yggdrasil.retrieve_readiness", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"blocking":false,"can_fix":false,"code":"sample","text":"sample"}],"ready":false}',
  });
  await client.yggdrasil.retrieveReadiness(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/readiness",
  ]);
});

test("yggdrasil.list_templates", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"id":"sample","name":"sample","parts":[{"health":"sample","kind":"job","name":"sample","port":-2147483648,"runtime":"sample"}],"sign_in":false}]',
  });
  await client.yggdrasil.listTemplates(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/templates",
  ]);
});
