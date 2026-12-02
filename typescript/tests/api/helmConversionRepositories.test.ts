// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  RegisterHelmConversionRepositoryRequestSerializer,
  HelmConversionPullRequestsRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("helm_conversion.repositories.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"allow_pull_requests":true,"attested_at":"2023-12-31T23:59:59.999-05:30","attested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","clone_secret_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","default_ref":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","provider":"gitlab","url":"sample"}]',
  });
  await client.helmConversion.repositories.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories",
  ]);
});

test("helm_conversion.repositories.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_pull_requests":true,"attested_at":"2023-12-31T23:59:59.999-05:30","attested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","clone_secret_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","default_ref":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","provider":"gitlab","url":"sample"}',
  });
  await client.helmConversion.repositories.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RegisterHelmConversionRepositoryRequestSerializer.parse(
      parseJson(
        '{"attestation":false,"clone_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","default_ref":"sample","provider":"gitlab","url":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories",
  ]);
});

test("helm_conversion.repositories.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.helmConversion.repositories.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("helm_conversion.repositories.update_pull_requests", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_pull_requests":true,"attested_at":"2023-12-31T23:59:59.999-05:30","attested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","clone_secret_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","default_ref":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","provider":"gitlab","url":"sample"}',
  });
  await client.helmConversion.repositories.updatePullRequests(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    HelmConversionPullRequestsRequestSerializer.parse(parseJson('{"allow":false}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6/pull-requests",
  ]);
});
