// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetOrgSettingsBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("workload_security.settings.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_hours":-2147483648,"platform_effective_hours":-2147483648}',
  });
  await client.workloadSecurity.settings.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/settings",
  ]);
});

test("workload_security.settings.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_hours":-2147483648,"platform_effective_hours":-2147483648}',
  });
  await client.workloadSecurity.settings.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetOrgSettingsBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/settings",
  ]);
});
