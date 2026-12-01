// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("managed_postgre_sq_ls.managed_postgresqls.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":2147483647,"name":"sample","node_tier":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready_instances":123456789,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}',
  });
  await client.managedPostgreSqLs.managedPostgresqls.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("managed_postgre_sq_ls.managed_postgresqls.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: "data: sample\n\n",
  });
  for await (const event of await client.managedPostgreSqLs.managedPostgresqls.listLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});
