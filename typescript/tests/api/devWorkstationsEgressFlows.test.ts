// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("dev_workstations_egress_flows.list_dev_workstation_egress_flows", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"flows":[{"count":-9007199254740993,"destination":"sample","kind":"identity","last_seen":"2024-03-15T10:30:45.123+02:00","verdict":"forwarded"}],"window_secs":9007199254740993}',
  });
  await client.devWorkstationsEgressFlows.listDevWorkstationEgressFlows(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/flows",
  ]);
});
