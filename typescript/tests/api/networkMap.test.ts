// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("network_map.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"collector":{"lost_events":-9007199254740993,"refused_edges":9007199254740993,"state":"healthy","uncovered_secs":-9007199254740993},"edges":[{"cuttable":true,"destination":"sample","direction":"ingress","first_seen":"2024-03-15T10:30:45.123+02:00","flow_count":9007199254740993,"id":"00000000-0000-0000-0000-000000000000","last_seen":"2023-12-31T23:59:59.999-05:30","protocol":"SCTP","source":"sample","verdict":"dropped"}],"nodes":[{"anonymous":false,"id":"sample","kind":"gateway","label":"sample"}],"since":"2024-03-15T10:30:45.123+02:00","truncated":false}',
  });
  await client.networkMap.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map",
  ]);
});
