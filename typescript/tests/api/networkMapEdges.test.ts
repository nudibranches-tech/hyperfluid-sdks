// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, EdgeActionBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("network_map.edges.cut", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"edge_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.networkMap.edges.cut(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    EdgeActionBodySerializer.parse(parseJson('{"reason":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/cut",
  ]);
});

test("network_map.edges.restore", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"edge_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.networkMap.edges.restore(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    EdgeActionBodySerializer.parse(parseJson('{"reason":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore",
  ]);
});

test("network_map.edges.retrieve_traffic", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"drop_reasons":[{"flows":-9007199254740993,"policy_denied":false,"reason":"sample"}],"drop_reasons_available":false,"dropped_per_sec":[{"at":"2023-12-31T23:59:59.999-05:30"}],"forwarded_per_sec":[{"at":"2023-12-31T23:59:59.999-05:30"}],"from":"2024-03-15T10:30:45.123+02:00","matched":false,"scope":"into_destination","step_secs":-9007199254740993,"to":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.networkMap.edges.retrieveTraffic(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/traffic",
  ]);
});
