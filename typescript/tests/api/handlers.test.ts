// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AddUserSerializer, CreateUserSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("handlers.delete_data_container", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.handlers.deleteDataContainer("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("handlers.create_organization_user", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","first_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_name":"sample"}',
  });
  await client.handlers.createOrganizationUser(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AddUserSerializer.parse(parseJson('{"email":"alice@example.com"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users",
  ]);
});

test("handlers.delete_organization_user", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.handlers.deleteOrganizationUser(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("handlers.create_user", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","first_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_name":"sample"}',
  });
  await client.handlers.createUser(
    CreateUserSerializer.parse(
      parseJson(
        '{"email":"alice@example.com","first_name":"sample","last_name":"sample","oauth_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/users"]);
});
