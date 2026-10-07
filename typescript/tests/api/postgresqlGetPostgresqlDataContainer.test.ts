// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("postgresql_get_postgresql_data_container.retrieve_data_container_postgresql", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","secret_name":"sample"}',
  });
  await client.postgresqlGetPostgresqlDataContainer.retrieveDataContainerPostgresql(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/postgresql/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
