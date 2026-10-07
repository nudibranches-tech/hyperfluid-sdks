// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreatePostgresqlDataContainerRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("postgresql_create_postgresql_data_container.create_postgresql_data_container", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample"}',
  });
  await client.postgresqlCreatePostgresqlDataContainer.createPostgresqlDataContainer(
    CreatePostgresqlDataContainerRequestBodySerializer.parse(
      parseJson(
        '{"data_dock_id":"00000000-0000-0000-0000-000000000000","managed_postgresql_user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/data-containers/postgresql"]);
});
