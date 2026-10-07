// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SetUserAttributesRequestSerializer,
  AddUserAttributeRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("user_attributes.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"users":[{"attributes":["sample"],"user_id":"00000000-0000-0000-0000-000000000000"}]}',
  });
  await client.userAttributes.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-attributes",
  ]);
});

test("user_attributes.list_organization_user_attributes", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attributes":["sample"]}',
  });
  await client.userAttributes.listOrganizationUserAttributes(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
  ]);
});

test("user_attributes.update_organization_user_attributes", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userAttributes.updateOrganizationUserAttributes(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetUserAttributesRequestSerializer.parse(parseJson('{"attributes":["sample"]}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
  ]);
});

test("user_attributes.create_organization_user_attribute", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userAttributes.createOrganizationUserAttribute(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AddUserAttributeRequestSerializer.parse(parseJson('{"attribute":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
  ]);
});

test("user_attributes.delete_organization_user_attribute", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.userAttributes.deleteOrganizationUserAttribute(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "attribute"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute",
  ]);
});
