// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateDataDockSecuritySettingsBodySerializer,
  UpdateOrgSecuritySettingsBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("security_api.settings.get_data_dock_security_settings_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"00000000-0000-0000-0000-000000000000","read_only_mode":false,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":true,"table_label_matching":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.securityApi.settings.getDataDockSecuritySettingsHandler(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings",
  ]);
});

test("security_api.settings.update_data_dock_security_settings_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"00000000-0000-0000-0000-000000000000","read_only_mode":false,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":true,"table_label_matching":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.securityApi.settings.updateDataDockSecuritySettingsHandler(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDataDockSecuritySettingsBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings",
  ]);
});

test("security_api.settings.get_org_security_settings_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}',
  });
  await client.securityApi.settings.getOrgSecuritySettingsHandler(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings",
  ]);
});

test("security_api.settings.update_org_security_settings_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}',
  });
  await client.securityApi.settings.updateOrgSecuritySettingsHandler(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateOrgSecuritySettingsBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings",
  ]);
});
