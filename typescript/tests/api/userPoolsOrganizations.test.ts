// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  OrganizationCreateSerializer,
  CustomerOrganizationUpdateSerializer,
  OrganizationConnectionSpecSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("user_pools.organizations.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":false}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":true,"sso_required":true},"slug":"sample"}],"total":9007199254740993}',
  });
  await client.userPools.organizations.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations",
  ]);
});

test("user_pools.organizations.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
  });
  await client.userPools.organizations.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    OrganizationCreateSerializer.parse(parseJson('{"name":"sample","slug":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations",
  ]);
});

test("user_pools.organizations.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
  });
  await client.userPools.organizations.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id",
  ]);
});

test("user_pools.organizations.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userPools.organizations.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id",
  ]);
});

test("user_pools.organizations.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
  });
  await client.userPools.organizations.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id",
    CustomerOrganizationUpdateSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id",
  ]);
});

test("user_pools.organizations.update_connection", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
  });
  await client.userPools.organizations.updateConnection(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id",
    OrganizationConnectionSpecSerializer.parse(
      parseJson(
        '{"client_id":"sample","client_secret":"sample","display_name":"sample","preset":"Microsoft"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection",
  ]);
});

test("user_pools.organizations.delete_connection", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
  });
  await client.userPools.organizations.deleteConnection(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection",
  ]);
});

test("user_pools.organizations.verify_domain", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
  });
  await client.userPools.organizations.verifyDomain(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pool_name",
    "org_id",
    "domain"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/domains/domain/verify",
  ]);
});
