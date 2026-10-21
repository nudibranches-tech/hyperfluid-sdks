// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateServiceAccountCrdRequestBodySerializer,
  UpdateServiceAccountCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("service_accounts.crd.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"iam_sa_client_id":"sample","iam_sa_credentials_path":"sample","iam_sa_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","public_client":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.serviceAccounts.crd.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateServiceAccountCrdRequestBodySerializer.parse(
      parseJson('{"client_id":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd",
  ]);
});

test("service_accounts.crd.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
  });
  await client.serviceAccounts.crd.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "client_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id",
  ]);
});

test("service_accounts.crd.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
  });
  await client.serviceAccounts.crd.update(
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

test("service_accounts.crd.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceAccounts.crd.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "client_id"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id",
  ]);
});

test("service_accounts.crd.rotate_secret", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
  });
  await client.serviceAccounts.crd.rotateSecret(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "client_id"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id/rotate-secret",
  ]);
});
