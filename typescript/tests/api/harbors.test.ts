// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  EnableSqlEngineRequestSerializer,
  EnvironmentGovernanceSerializer,
  SetHarborNetworkIsolationRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("harbors.list_data_docks", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}]',
  });
  await client.harbors.listDataDocks("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks",
  ]);
});

test("harbors.enable_sql_engine", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data_dock_slug":"sample"}',
  });
  await client.harbors.enableSqlEngine(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    EnableSqlEngineRequestSerializer.parse(parseJson('{"name":"sample","slug":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql-engine/enable",
  ]);
});

test("harbors.list_organization_environments_directory", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"name":"sample","slug":"sample"}]',
  });
  await client.harbors.listOrganizationEnvironmentsDirectory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/directory",
  ]);
});

test("harbors.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"id":"00000000-0000-0000-0000-000000000000","name":"sample","namespace":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample"}]',
  });
  await client.harbors.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors",
  ]);
});

test("harbors.retrieve_governance", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"discoverable":true}',
  });
  await client.harbors.retrieveGovernance(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance",
  ]);
});

test("harbors.update_governance", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"discoverable":true}',
  });
  await client.harbors.updateGovernance(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    EnvironmentGovernanceSerializer.parse(parseJson('{"discoverable":true}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance",
  ]);
});

test("harbors.retrieve_network_isolation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"network_isolation":"strict"}',
  });
  await client.harbors.retrieveNetworkIsolation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation",
  ]);
});

test("harbors.update_network_isolation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"network_isolation":"strict"}',
  });
  await client.harbors.updateNetworkIsolation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetHarborNetworkIsolationRequestSerializer.parse(
      parseJson('{"network_isolation":"strict"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation",
  ]);
});
