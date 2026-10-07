// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateServiceAccountCrdRequestBodySerializer,
  UpdateServiceAccountCrdRequestBodySerializer,
  SetServiceAccountAttributesRequestSerializer,
  AddServiceAccountAttributeRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("service_accounts.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"iam_sa_client_id":"sample","iam_sa_credentials_path":"sample","iam_sa_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","public_client":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.serviceAccounts.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateServiceAccountCrdRequestBodySerializer.parse(
      parseJson('{"client_id":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd",
  ]);
});

test("service_accounts.retrieve_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
  });
  await client.serviceAccounts.retrieveCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "client_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id",
  ]);
});

test("service_accounts.update_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
  });
  await client.serviceAccounts.updateCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "client_id",
    UpdateServiceAccountCrdRequestBodySerializer.parse(
      parseJson(
        '{"enabled":true,"public_client":false,"redirect_uris":["sample"],"web_origins":["sample"]}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id",
  ]);
});

test("service_accounts.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceAccounts.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "client_id"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id",
  ]);
});

test("service_accounts.rotate_secret_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
  });
  await client.serviceAccounts.rotateSecretCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "client_id"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id/rotate-secret",
  ]);
});

test("service_accounts.list_attributes", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attributes":["sample"]}',
  });
  await client.serviceAccounts.listAttributes(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
  ]);
});

test("service_accounts.update_attributes", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceAccounts.updateAttributes(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetServiceAccountAttributesRequestSerializer.parse(
      parseJson('{"attributes":["sample"]}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
  ]);
});

test("service_accounts.create_attribute", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceAccounts.createAttribute(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AddServiceAccountAttributeRequestSerializer.parse(parseJson('{"attribute":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
  ]);
});

test("service_accounts.delete_attribute", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceAccounts.deleteAttribute(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "attribute"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute",
  ]);
});

test("service_accounts.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"service_accounts":[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"iam_sa_client_id":"sample","iam_sa_credentials_path":"sample","iam_sa_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","public_client":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.serviceAccounts.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts",
  ]);
});

test("service_accounts.download", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_url":"sample","auth_uri":"sample","client_id":"sample","client_secret":"sample","issuer":"sample","org":"sample","org_id":"00000000-0000-0000-0000-000000000000","token_uri":"sample"}',
  });
  await client.serviceAccounts.download(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/download",
  ]);
});
