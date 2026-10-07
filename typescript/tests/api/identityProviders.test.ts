// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateIdentityProviderRequestSerializer,
  UpdateIdentityProviderRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("identity_providers.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"alias":"sample","client_id":"sample","display_name":"sample","enabled":true,"kind":"google"}]',
  });
  await client.identityProviders.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers",
  ]);
});

test("identity_providers.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"alias":"sample","client_id":"sample","display_name":"sample","enabled":true,"kind":"google"}',
  });
  await client.identityProviders.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateIdentityProviderRequestSerializer.parse(
      parseJson(
        '{"alias":"sample","client_id":"sample","client_secret":"sample","display_name":"sample","kind":"github"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers",
  ]);
});

test("identity_providers.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"alias":"sample","client_id":"sample","display_name":"sample","enabled":true,"kind":"google"}',
  });
  await client.identityProviders.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "alias"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias",
  ]);
});

test("identity_providers.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"alias":"sample","client_id":"sample","display_name":"sample","enabled":true,"kind":"google"}',
  });
  await client.identityProviders.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "alias",
    UpdateIdentityProviderRequestSerializer.parse(
      parseJson('{"client_id":"sample","display_name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias",
  ]);
});

test("identity_providers.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.identityProviders.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6", "alias");
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias",
  ]);
});
