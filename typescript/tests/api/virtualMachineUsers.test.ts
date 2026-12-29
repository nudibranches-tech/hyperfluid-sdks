// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateVirtualMachineUserCrdRequestBodySerializer,
  PatchVirtualMachineUserRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("virtual_machine_users.list_organization_virtual_machine_users", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","has_password":true,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","username":"sample","virtual_machine_id":"00000000-0000-0000-0000-000000000000"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.virtualMachineUsers.listOrganizationVirtualMachineUsers(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users",
  ]);
});

test("virtual_machine_users.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.virtualMachineUsers.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateVirtualMachineUserCrdRequestBodySerializer.parse(
      parseJson('{"username":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/crd",
  ]);
});

test("virtual_machine_users.list_organization_virtual_machine_users_tags", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"tags":["sample"]}',
  });
  await client.virtualMachineUsers.listOrganizationVirtualMachineUsersTags(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/tags",
  ]);
});

test("virtual_machine_users.retrieve_organization_virtual_machine_user", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.virtualMachineUsers.retrieveOrganizationVirtualMachineUser(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("virtual_machine_users.update_organization_virtual_machine_user", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.virtualMachineUsers.updateOrganizationVirtualMachineUser(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchVirtualMachineUserRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("virtual_machine_users.delete_organization_virtual_machine_user_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.virtualMachineUsers.deleteOrganizationVirtualMachineUserCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});
