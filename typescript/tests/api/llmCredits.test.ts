// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("llm_credits.list_organization_sapience_credits", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"balance_micro_credits":-9007199254740993,"lifetime_granted_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.llmCredits.listOrganizationSapienceCredits(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits",
  ]);
});

test("llm_credits.retrieve_organization_sapience_credits_by_model", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"models":[{"calls":-9007199254740993,"model_id":"sample","spent_micro_credits":9007199254740993}]}',
  });
  await client.llmCredits.retrieveOrganizationSapienceCreditsByModel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/by-model",
  ]);
});

test("llm_credits.retrieve_organization_sapience_credits_ledger", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"lines":[{"amount_micro_credits":-9007199254740993,"balance_after_micro_credits":9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"sample"}],"total":9007199254740993}',
  });
  await client.llmCredits.retrieveOrganizationSapienceCreditsLedger(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/ledger",
  ]);
});
