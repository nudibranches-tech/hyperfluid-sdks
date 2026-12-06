// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  AcknowledgeDirectAccessChangeBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("access_requests.access.direct_changes.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"changes":[{"actor_unknown":true,"change":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","untrusted_text":{}}],"unacknowledged":-2147483648}',
  });
  await client.accessRequests.access.directChanges.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes",
  ]);
});

test("access_requests.access.direct_changes.acknowledge", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"actor_unknown":false,"change":"sample","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","untrusted_text":{}}',
  });
  await client.accessRequests.access.directChanges.acknowledge(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AcknowledgeDirectAccessChangeBodySerializer.parse(parseJson('{"note":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/acknowledge",
  ]);
});
