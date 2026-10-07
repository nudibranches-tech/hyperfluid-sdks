// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateForgejoRunnerRequestSerializer,
  UpdateForgejoRunnerRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("forgejo_runners.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"allowlists":["sample"],"extra_egress_fqdns":["sample"],"flavor":{"kind":"s"},"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","replicas":2147483647,"resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"effective_egress_fqdns":["sample"],"registered":true,"unresolved_allowlists":["sample"]}}]',
  });
  await client.forgejoRunners.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners",
  ]);
});

test("forgejo_runners.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowlists":["sample"],"extra_egress_fqdns":["sample"],"flavor":{"kind":"s"},"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","replicas":2147483647,"resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"effective_egress_fqdns":["sample"],"registered":true,"unresolved_allowlists":["sample"]}}',
  });
  await client.forgejoRunners.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateForgejoRunnerRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners",
  ]);
});

test("forgejo_runners.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowlists":["sample"],"extra_egress_fqdns":["sample"],"flavor":{"kind":"s"},"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","replicas":2147483647,"resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"effective_egress_fqdns":["sample"],"registered":true,"unresolved_allowlists":["sample"]}}',
  });
  await client.forgejoRunners.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners/name",
  ]);
});

test("forgejo_runners.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.forgejoRunners.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners/name",
  ]);
});

test("forgejo_runners.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowlists":["sample"],"extra_egress_fqdns":["sample"],"flavor":{"kind":"s"},"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","replicas":2147483647,"resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"effective_egress_fqdns":["sample"],"registered":true,"unresolved_allowlists":["sample"]}}',
  });
  await client.forgejoRunners.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    UpdateForgejoRunnerRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners/name",
  ]);
});
