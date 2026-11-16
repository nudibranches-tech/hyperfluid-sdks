// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  ReplaceWorkstationScmCredentialRequestSerializer,
  RefreshWorkstationScmCredentialRequestSerializer,
  VerifyScmTokenRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_scm_credential.update_dev_workstation_scm_credential", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}',
  });
  await client.devWorkstationsScmCredential.updateDevWorkstationScmCredential(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ReplaceWorkstationScmCredentialRequestSerializer.parse(
      parseJson('{"scm_secret_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential",
  ]);
});

test("dev_workstations_scm_credential.check_health", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_rotate_in_place":false,"checked_at":"2024-03-15T10:30:45.123+02:00","provider":"sample","refresh_observed":true,"remint_observed":false,"restart_observed":false,"source":"minted","state":"expired"}',
  });
  await client.devWorkstationsScmCredential.checkHealth(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/health",
  ]);
});

test("dev_workstations_scm_credential.refresh_scm_credential", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"requested_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.devWorkstationsScmCredential.refreshScmCredential(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RefreshWorkstationScmCredentialRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/refresh",
  ]);
});

test("dev_workstations_scm_credential.scm_credential_restart_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"requested_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.devWorkstationsScmCredential.scmCredentialRestartDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/restart",
  ]);
});

test("dev_workstations_scm_credential.verify_scm_token", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"login_changed":false,"missing_scopes":["sample"],"state":"valid"}',
  });
  await client.devWorkstationsScmCredential.verifyScmToken(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    VerifyScmTokenRequestSerializer.parse(parseJson('{"token":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/verify",
  ]);
});
