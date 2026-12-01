// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("monitoring.bifrost.list_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"events":[{"ts":"sample"}],"range":"sample","start":-9007199254740993}',
  });
  await client.monitoring.bifrost.listEvents("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/events",
  ]);
});

test("monitoring.bifrost.retrieve_overview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"distinct_principals":-9007199254740993,"distinct_tables":9007199254740993,"end":-9007199254740993,"error_rate":-0.000123456789,"range":"sample","start":-9007199254740993,"total_queries":-9007199254740993}',
  });
  await client.monitoring.bifrost.retrieveOverview(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/overview",
  ]);
});
