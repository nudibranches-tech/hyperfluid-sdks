// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetSelfLimitsRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("llm_token_budgets.budgets.limits.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"limits":[{"budget_window":"month","limit_tokens":-9007199254740993,"scope":"sample"}]}',
  });
  await client.llmTokenBudgets.budgets.limits.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits",
  ]);
});

test("llm_token_budgets.budgets.limits.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"limits":[{"budget_window":"month","limit_tokens":-9007199254740993,"scope":"sample"}]}',
  });
  await client.llmTokenBudgets.budgets.limits.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetSelfLimitsRequestSerializer.parse(
      parseJson(
        '{"limits":[{"budget_window":"month","limit_tokens":9007199254740993,"scope":"sample"}]}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits",
  ]);
});
