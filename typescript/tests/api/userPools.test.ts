// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateUserPoolRequestSerializer,
  UserPoolSpecSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("user_pools.retrieve_organization_harbor_user_pool_policy", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"enabled":false,"open_sign_up":true,"organization_connections":false,"social_connections":true,"without_mfa":false}',
  });
  await client.userPools.retrieveOrganizationHarborUserPoolPolicy(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pool-policy",
  ]);
});

test("user_pools.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"name":"sample","spec":{"displayName":"sample"}}]',
  });
  await client.userPools.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools",
  ]);
});

test("user_pools.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"name":"sample","spec":{"displayName":"sample"}}',
  });
  await client.userPools.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateUserPoolRequestSerializer.parse(
      parseJson('{"name":"sample","spec":{"displayName":"sample"}}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools",
  ]);
});

test("user_pools.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"name":"sample","spec":{"displayName":"sample"}}',
  });
  await client.userPools.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name",
  ]);
});

test("user_pools.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"name":"sample","spec":{"displayName":"sample"}}',
  });
  await client.userPools.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    UserPoolSpecSerializer.parse(parseJson('{"displayName":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name",
  ]);
});

test("user_pools.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userPools.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name",
  ]);
});

test("user_pools.list_activity", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"kind":"sample","time":9007199254740993}]',
  });
  await client.userPools.listActivity(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/activity",
  ]);
});

test("user_pools.retrieve_summary", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"failed_sign_ins_24h":-9007199254740993,"monthly_active_users":9007199254740993,"passkey_sign_ins_24h":-9007199254740993,"sign_ins_24h":9007199254740993,"users":-9007199254740993}',
  });
  await client.userPools.retrieveSummary(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/summary",
  ]);
});
