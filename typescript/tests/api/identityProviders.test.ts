// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateIdentityProviderRequestSerializer,
  ImportSamlMetadataRequestSerializer,
  UpdateIdentityProviderRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("identity_providers.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"providers":[{"alias":"sample","display_name":"sample","enabled":true,"kind":"saml","managed_by_platform":true,"suspended_by_platform":false}],"sign_in_enforced_by_platform":true}',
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
    body: '{"alias":"sample","display_name":"sample","enabled":true,"kind":"saml","managed_by_platform":true,"suspended_by_platform":false}',
  });
  await client.identityProviders.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateIdentityProviderRequestSerializer.parse(
      parseJson('{"alias":"sample","display_name":"sample","kind":"oidc"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers",
  ]);
});

test("identity_providers.saml_metadata", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"signing_certificates":["sample"]}',
  });
  await client.identityProviders.samlMetadata(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ImportSamlMetadataRequestSerializer.parse(parseJson('{"metadata_xml":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/saml-metadata",
  ]);
});

test("identity_providers.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"alias":"sample","display_name":"sample","enabled":true,"kind":"saml","managed_by_platform":true,"suspended_by_platform":false}',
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
    body: '{"alias":"sample","display_name":"sample","enabled":true,"kind":"saml","managed_by_platform":true,"suspended_by_platform":false}',
  });
  await client.identityProviders.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "alias",
    UpdateIdentityProviderRequestSerializer.parse(parseJson('{"display_name":"sample"}'))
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
