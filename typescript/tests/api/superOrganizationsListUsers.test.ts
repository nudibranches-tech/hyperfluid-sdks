// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("super_organizations_list_users.list_organization_users", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","first_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_name":"sample","roles":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":true,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}]}]',
  });
  await client.superOrganizationsListUsers.listOrganizationUsers(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users",
  ]);
});
