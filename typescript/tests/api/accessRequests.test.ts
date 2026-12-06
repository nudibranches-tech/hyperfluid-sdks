// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("access_requests.list_organization_service_account_access", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_act_as":[{"display":"sample","user_id":"00000000-0000-0000-0000-000000000000"}],"hidden_lines":123456789,"lines":[{"can_relinquish":true,"can_renew":false,"origin":{"kind":"request","decided_by_platform":true,"request_id":"00000000-0000-0000-0000-000000000000"},"principal":{"display":"sample","id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"},"through":"group"}]}',
  });
  await client.accessRequests.listOrganizationServiceAccountAccess(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/access",
  ]);
});
