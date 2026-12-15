// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, InvitationCreateSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("user_pools.organizations.invitations.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"email":"alice@example.com","id":"sample","roles":["sample"],"status":"sample"}]',
  });
  await client.userPools.organizations.invitations.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/invitations",
  ]);
});

test("user_pools.organizations.invitations.create", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userPools.organizations.invitations.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id",
    InvitationCreateSerializer.parse(parseJson('{"email":"alice@example.com"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/invitations",
  ]);
});

test("user_pools.organizations.invitations.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userPools.organizations.invitations.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id",
    "invitation_id"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/invitations/invitation_id",
  ]);
});
