// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("access_requests.access.list_inventory", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"counts":{"changed_without_request":-123456789,"direct_outside_groups":-2147483648,"ending_in_7_days":2147483647,"roles_changed_since_request":2147483647,"sensitive_holders":-2147483648},"lines":[{"can_relinquish":false,"can_renew":false,"origin":{"kind":"request","decided_by_platform":false,"request_id":"00000000-0000-0000-0000-000000000000"},"principal":{"display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","principal_type":"sample"},"through":"role_binding"}],"people":123456789,"service_accounts":-2147483648,"total":2147483647}',
  });
  await client.accessRequests.access.listInventory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/inventory",
  ]);
});

test("access_requests.access.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"can_relinquish":false,"can_renew":true,"origin":{"kind":"request","decided_by_platform":true,"request_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"principal":{"display":"sample","id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"},"through":"group"}]',
  });
  await client.accessRequests.access.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/me/access",
  ]);
});
