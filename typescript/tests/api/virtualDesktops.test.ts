// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  OpenVirtualDesktopBluewarpSessionBodySerializer,
  SetVirtualDesktopTransportBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("virtual_desktops.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"clipboard":false,"file_transfer":false,"guest_username":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","open_sessions":2147483647,"ready":false,"transport":{"bluewarp_allowed":true,"bluewarp_available":true,"bluewarp_ready":true,"default":"bluewarp","rdp_allowed":true},"virtual_machine_id":"00000000-0000-0000-0000-000000000000"}]}',
  });
  await client.virtualDesktops.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops",
  ]);
});

test("virtual_desktops.create_organization_virtual_machine_bluewarp_session", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"expires_at":"2023-12-31T23:59:59.999-05:30","grants":["view"],"host_certificate_hashes":["sample"],"host_identity_sha256":"sample","lease_seconds":-9007199254740993,"output":{"fps":-123456789,"height":123456789,"width":2147483647},"relay_url":"sample","session_expires_at":"2024-03-15T10:30:45.123+02:00","session_id":"00000000-0000-0000-0000-000000000000","ticket":"sample","token":"sample"}',
  });
  await client.virtualDesktops.createOrganizationVirtualMachineBluewarpSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    OpenVirtualDesktopBluewarpSessionBodySerializer.parse(
      parseJson('{"client":"native","key_algorithm":"Ed25519","key_thumbprint":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions",
  ]);
});

test("virtual_desktops.renew_organization_virtual_machine_bluewarp_session", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"expires_at":"2023-12-31T23:59:59.999-05:30","grants":["view"],"token":"sample"}',
  });
  await client.virtualDesktops.renewOrganizationVirtualMachineBluewarpSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew",
  ]);
});

test("virtual_desktops.create_organization_virtual_machine_desktop_session", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"clipboard":false,"destination":"sample","expires_at":"2023-12-31T23:59:59.999-05:30","file_transfer":true,"gateway_url":"sample","password":"sample","session_expires_at":"2023-12-31T23:59:59.999-05:30","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","token":"sample","username":"sample"}',
  });
  await client.virtualDesktops.createOrganizationVirtualMachineDesktopSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-sessions",
  ]);
});

test("virtual_desktops.update_organization_virtual_machine_desktop_transport", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.virtualDesktops.updateOrganizationVirtualMachineDesktopTransport(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetVirtualDesktopTransportBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-transport",
  ]);
});
