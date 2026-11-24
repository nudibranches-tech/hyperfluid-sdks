// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  RegisterRedTeamRepositoryRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("red_team.repositories.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"attested_at":"2024-03-15T10:30:45.123+02:00","attested_by":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","provider":"forgejo","tracked_ref":"sample","url":"sample"}]',
  });
  await client.redTeam.repositories.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/repositories",
  ]);
});

test("red_team.repositories.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attested_at":"2024-03-15T10:30:45.123+02:00","attested_by":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","provider":"forgejo","tracked_ref":"sample","url":"sample"}',
  });
  await client.redTeam.repositories.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RegisterRedTeamRepositoryRequestSerializer.parse(
      parseJson(
        '{"attestation":false,"provider":"github","tracked_ref":"sample","url":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/repositories",
  ]);
});

test("red_team.repositories.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.redTeam.repositories.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("red_team.repositories.retrieve_trend", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"points":[{"created_at":"2023-12-31T23:59:59.999-05:30","profile":"deep","run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","scoped":false,"status":"cancelling","trigger":"api"}],"repository_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.redTeam.repositories.retrieveTrend(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6/trend",
  ]);
});
