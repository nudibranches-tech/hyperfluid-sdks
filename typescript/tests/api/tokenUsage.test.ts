// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("token_usage.list_by_model", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"input_tokens":-9007199254740993,"model":"sample","output_tokens":-9007199254740993,"request_count":9007199254740993}]',
  });
  await client.tokenUsage.listByModel("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/by-model",
  ]);
});

test("token_usage.list_by_principal", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"input_tokens":-9007199254740993,"output_tokens":9007199254740993,"principal_id":"sample","principal_type":"sample","request_count":-9007199254740993}]',
  });
  await client.tokenUsage.listByPrincipal("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/by-principal",
  ]);
});

test("token_usage.retrieve_report", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  await client.tokenUsage.retrieveReport("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/report.pdf",
  ]);
});

test("token_usage.retrieve_summary", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"input_tokens":-9007199254740993,"output_tokens":9007199254740993,"request_count":-9007199254740993,"total_tokens":9007199254740993}',
  });
  await client.tokenUsage.retrieveSummary("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/summary",
  ]);
});

test("token_usage.list_timeseries_by_model", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"input_tokens":-9007199254740993,"model":"sample","output_tokens":-9007199254740993,"ts":9007199254740993}]',
  });
  await client.tokenUsage.listTimeseriesByModel("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-model",
  ]);
});

test("token_usage.list_timeseries_by_principal", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"input_tokens":-9007199254740993,"output_tokens":9007199254740993,"principal_id":"sample","principal_type":"sample","ts":-9007199254740993}]',
  });
  await client.tokenUsage.listTimeseriesByPrincipal(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-principal",
  ]);
});
