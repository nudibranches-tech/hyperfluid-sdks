// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateDomainVerificationRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("domain_verifications.list_organization_domains", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}]',
  });
  await client.domainVerifications.listOrganizationDomains(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains",
  ]);
});

test("domain_verifications.create_organization_domain", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}',
  });
  await client.domainVerifications.createOrganizationDomain(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateDomainVerificationRequestBodySerializer.parse(parseJson('{"apex":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains",
  ]);
});

test("domain_verifications.retrieve_organization_domain", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}',
  });
  await client.domainVerifications.retrieveOrganizationDomain(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("domain_verifications.delete_organization_domain", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.domainVerifications.deleteOrganizationDomain(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("domain_verifications.rotate_token_organization_domain", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}',
  });
  await client.domainVerifications.rotateTokenOrganizationDomain(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/rotate-token",
  ]);
});

test("domain_verifications.verify_now_organization_domain", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}',
  });
  await client.domainVerifications.verifyNowOrganizationDomain(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify-now",
  ]);
});
