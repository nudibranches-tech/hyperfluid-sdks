// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  OpenVirtualDesktopBluewarpSessionBodySerializer,
  OptOutOfDesktopChannelsBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("virtual_desktops.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"clipboard":false,"file_transfer":true,"guest_username":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","open_sessions":-2147483648,"ready":false,"transport":{"bluewarp_ready":false,"restart_required":true},"virtual_machine_id":"00000000-0000-0000-0000-000000000000"}]}',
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
    body: '{"channels":{"audio":{"in":"not_on_this_desktop","out":"off_by_organization"},"clipboard":{"from_desktop":"allowed","to_desktop":"not_on_this_desktop"},"display":{"resize":"next_session"},"drive":{"read":"off_while_recording","write":"off_while_recording"},"file":{"from_desktop":"off_while_recording","to_desktop":"next_session"}},"expires_at":"2024-03-15T10:30:45.123+02:00","grants":["audio_in"],"host_certificate_hashes":["sample"],"host_identity_sha256":"sample","lease_seconds":9007199254740993,"output":{"fps":2147483647,"height":2147483647,"width":123456789},"relay_url":"sample","session_expires_at":"2023-12-31T23:59:59.999-05:30","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ticket":"sample","token":"sample"}',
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
    body: '{"channels":{"audio":{"in":"not_on_this_desktop","out":"off_by_organization"},"clipboard":{"from_desktop":"allowed","to_desktop":"not_on_this_desktop"},"display":{"resize":"next_session"},"drive":{"read":"off_while_recording","write":"off_while_recording"},"file":{"from_desktop":"off_while_recording","to_desktop":"next_session"}},"expires_at":"2024-03-15T10:30:45.123+02:00","grants":["audio_in"],"token":"sample"}',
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

test("virtual_desktops.update_organization_virtual_machine_desktop_channels", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"clipboard":false,"file_transfer":false,"guest_username":"sample","owner_is_member":false,"owner_user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready":false}',
  });
  await client.virtualDesktops.updateOrganizationVirtualMachineDesktopChannels(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    OptOutOfDesktopChannelsBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop/channels",
  ]);
});
