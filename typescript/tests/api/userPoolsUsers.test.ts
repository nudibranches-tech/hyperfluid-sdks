// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UserInviteSerializer,
  UserUpdateSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("user_pools.users.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"connections":["sample"],"email_verified":true,"enabled":false,"id":"sample"}],"total":9007199254740993}',
  });
  await client.userPools.users.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/users",
  ]);
});

test("user_pools.users.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connections":["sample"],"email_verified":true,"enabled":false,"id":"sample"}',
  });
  await client.userPools.users.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    UserInviteSerializer.parse(parseJson('{"email":"alice@example.com"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/users",
  ]);
});

test("user_pools.users.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userPools.users.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "user_id"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/users/user_id",
  ]);
});

test("user_pools.users.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connections":["sample"],"email_verified":true,"enabled":false,"id":"sample"}',
  });
  await client.userPools.users.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "user_id",
    UserUpdateSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/users/user_id",
  ]);
});

test("user_pools.users.password_reset", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userPools.users.passwordReset(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "user_id"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/users/user_id/password-reset",
  ]);
});
