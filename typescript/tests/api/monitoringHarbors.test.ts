// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("monitoring.harbors.retrieve_container_apps_usage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"apps":[{"app_id":"00000000-0000-0000-0000-000000000000","cpu_allocation_millicores":-2147483648,"cpu_millicores":[{"ts":-9007199254740993}],"instances":[{"name":"sample","restarts":-9007199254740993}],"memory_limit_mib":-2147483648,"memory_mib":[{"ts":9007199254740993}],"restarts":9007199254740993}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","range":"sample"}',
  });
  await client.monitoring.harbors.retrieveContainerAppsUsage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/usage",
  ]);
});

test("monitoring.harbors.retrieve_virtual_machines_usage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"harbor_id":"00000000-0000-0000-0000-000000000000","range":"sample","virtual_machines":[{"cpu_millicores":[{"ts":9007199254740993}],"memory_mib":[{"ts":-9007199254740993}],"name":"sample"}]}',
  });
  await client.monitoring.harbors.retrieveVirtualMachinesUsage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/usage",
  ]);
});

test("monitoring.harbors.retrieve_volumes_usage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"harbor_id":"00000000-0000-0000-0000-000000000000","volumes":[{"name":"sample"}]}',
  });
  await client.monitoring.harbors.retrieveVolumesUsage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/usage",
  ]);
});
