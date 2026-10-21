// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetKeyBudgetBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("llm_credits.budgets.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"budgets":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2024-03-15T10:30:45.123+02:00","window":"daily"}]}',
  });
  await client.llmCredits.budgets.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets",
  ]);
});

test("llm_credits.budgets.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2023-12-31T23:59:59.999-05:30","window":"rolling4h"}',
  });
  await client.llmCredits.budgets.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetKeyBudgetBodySerializer.parse(
      parseJson(
        '{"api_key_id":"00000000-0000-0000-0000-000000000000","credits":9007199254740993,"window":"monthly"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets",
  ]);
});

test("llm_credits.budgets.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.llmCredits.budgets.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
