// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SetServiceAccountAttributesRequestSerializer,
  AddServiceAccountAttributeRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("service_accounts.attributes.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attributes":["sample"]}',
  });
  await client.serviceAccounts.attributes.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
  ]);
});

test("service_accounts.attributes.update", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceAccounts.attributes.update(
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

test("service_accounts.attributes.create", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceAccounts.attributes.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AddServiceAccountAttributeRequestSerializer.parse(parseJson('{"attribute":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
  ]);
});

test("service_accounts.attributes.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceAccounts.attributes.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "attribute"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute",
  ]);
});
