// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("airflow_connections.list_organization_airflow_foreign_connections", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connections":[{"conn_id":"sample","conn_type":"sample","reachability":"disabled_by_rule"}],"truncated":false}',
  });
  await client.airflowConnections.listOrganizationAirflowForeignConnections(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/foreign-connections",
  ]);
});
