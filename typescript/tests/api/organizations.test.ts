// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateOrganizationRequestBodySerializer,
  SetOrganizationLogsRetentionRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("organizations.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}]',
  });
  await client.organizations.list();
  assert.deepEqual(requests, ["GET /api/v1/organizations"]);
});

test("organizations.create_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.organizations.createCrd(
    CreateOrganizationRequestBodySerializer.parse(
      parseJson('{"name":"sample","slug":"sample"}')
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/organizations/crd"]);
});

test("organizations.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}',
  });
  await client.organizations.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("organizations.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.organizations.deleteCrd("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("organizations.update_logs_retention", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}',
  });
  await client.organizations.updateLogsRetention(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetOrganizationLogsRetentionRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs-retention",
  ]);
});

test("organizations.retrieve_overview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ai_agents":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"app_instances":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false},"catalogs":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"container_apps":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"dashboards":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"databases":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"dev_workstations":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"key_value_caches":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"message_queues":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"model_servings":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false},"nextflow":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"pipelines":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"rabbitmqs":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"registry_projects":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"sql_clusters":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false}}',
  });
  await client.organizations.retrieveOverview("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview",
  ]);
});
