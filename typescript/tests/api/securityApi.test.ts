// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateContextProviderBodySerializer,
  UpdateContextualRestrictionBodySerializer,
  UpdateDataDockSecuritySettingsBodySerializer,
  CreateContextProviderBodySerializer,
  CreateContextualRestrictionBodySerializer,
  UpdateOrgSecuritySettingsBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("security_api.retrieve_context_provider", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.securityApi.retrieveContextProvider(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("security_api.update_context_provider", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.securityApi.updateContextProvider(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateContextProviderBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("security_api.delete_context_provider", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.securityApi.deleteContextProvider("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("security_api.sync_context_provider", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.securityApi.syncContextProvider("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6/sync",
  ]);
});

test("security_api.retrieve_contextual_restriction", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
  });
  await client.securityApi.retrieveContextualRestriction(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("security_api.update_contextual_restriction", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
  });
  await client.securityApi.updateContextualRestriction(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateContextualRestrictionBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("security_api.delete_contextual_restriction", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.securityApi.deleteContextualRestriction(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("security_api.get_data_dock_security_settings_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.securityApi.getDataDockSecuritySettingsHandler(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings",
  ]);
});

test("security_api.update_data_dock_security_settings_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.securityApi.updateDataDockSecuritySettingsHandler(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDataDockSecuritySettingsBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings",
  ]);
});

test("security_api.list_org_context_providers", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"providers":[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.securityApi.listOrgContextProviders(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers",
  ]);
});

test("security_api.create_org_context_provider", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.securityApi.createOrgContextProvider(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateContextProviderBodySerializer.parse(
      parseJson(
        '{"config":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"name":"sample","provider_type":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers",
  ]);
});

test("security_api.list_org_contextual_restrictions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"restrictions":[{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","priority":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}]}',
  });
  await client.securityApi.listOrgContextualRestrictions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions",
  ]);
});

test("security_api.create_org_contextual_restriction", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
  });
  await client.securityApi.createOrgContextualRestriction(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateContextualRestrictionBodySerializer.parse(
      parseJson(
        '{"data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"name":"sample","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions",
  ]);
});

test("security_api.retrieve_effective", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"column_label_matching":false,"contextual_restrictions_enabled":true,"office_hours_enabled":false,"read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"zero_trust_mode":false}',
  });
  await client.securityApi.retrieveEffective(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/effective",
  ]);
});

test("security_api.get_org_security_settings_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}',
  });
  await client.securityApi.getOrgSecuritySettingsHandler(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings",
  ]);
});

test("security_api.update_org_security_settings_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}',
  });
  await client.securityApi.updateOrgSecuritySettingsHandler(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateOrgSecuritySettingsBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings",
  ]);
});

test("security_api.retrieve_org_user_context", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attribute_sources":{"alpha":"sample"},"attributes":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"user_id":"sample"}',
  });
  await client.securityApi.retrieveOrgUserContext(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "user_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/user_id/context",
  ]);
});
