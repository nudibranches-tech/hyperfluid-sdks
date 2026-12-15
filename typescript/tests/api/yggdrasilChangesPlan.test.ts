// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  EditPlanRequestSerializer,
  GeneratePlanRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.changes.plan.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"retype_field"}],"edges":[{"from":"sample","op":"add","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"add"}],"layers":["code"],"node":"sample"}],"v":-2147483648},"hash":"sample","invariants":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}],"notes":[{"about":["sample"],"id":"sample","source":"ai","text":"sample"}],"plan_id":"00000000-0000-0000-0000-000000000000","revision":123456789,"scope":"cross_boundary","source":"ai","stale":false,"tasks":[{"executor":{"kind":"human"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key":"sample","status":"cancelled"}]}',
  });
  await client.yggdrasil.changes.plan.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    EditPlanRequestSerializer.parse(
      parseJson(
        '{"doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"add_field"}],"edges":[{"from":"sample","op":"remove","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"remove"}],"layers":["functional"],"node":"sample"}],"v":123456789},"expected_hash":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan",
  ]);
});

test("yggdrasil.changes.plan.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: 'data: {"type":"capability","purpose":"sample","slug":"sample","title":"sample"}\n\n',
  });
  for await (const event of await client.yggdrasil.changes.plan.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    GeneratePlanRequestSerializer.parse(parseJson("{}"))
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan",
  ]);
});

test("yggdrasil.changes.plan.keep", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"retype_field"}],"edges":[{"from":"sample","op":"add","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"add"}],"layers":["code"],"node":"sample"}],"v":-2147483648},"hash":"sample","invariants":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}],"notes":[{"about":["sample"],"id":"sample","source":"ai","text":"sample"}],"plan_id":"00000000-0000-0000-0000-000000000000","revision":123456789,"scope":"cross_boundary","source":"ai","stale":false,"tasks":[{"executor":{"kind":"human"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key":"sample","status":"cancelled"}]}',
  });
  await client.yggdrasil.changes.plan.keep(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan/keep",
  ]);
});
