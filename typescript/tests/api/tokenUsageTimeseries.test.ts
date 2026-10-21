// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("token_usage.timeseries.list_by_model", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"input_tokens":-9007199254740993,"model":"sample","output_tokens":-9007199254740993,"ts":9007199254740993}]',
  });
  await client.tokenUsage.timeseries.listByModel("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-model",
  ]);
});

test("token_usage.timeseries.list_by_principal", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"input_tokens":-9007199254740993,"output_tokens":9007199254740993,"principal_id":"sample","principal_type":"sample","ts":-9007199254740993}]',
  });
  await client.tokenUsage.timeseries.listByPrincipal(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-principal",
  ]);
});
