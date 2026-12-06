// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetServiceAccountSponsorRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("service_accounts.retrieve_sponsor", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"removed_grants":-2147483648}',
  });
  await client.serviceAccounts.retrieveSponsor(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/sponsor",
  ]);
});

test("service_accounts.update_sponsor", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"removed_grants":-2147483648}',
  });
  await client.serviceAccounts.updateSponsor(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetServiceAccountSponsorRequestSerializer.parse(
      parseJson('{"user_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/sponsor",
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
