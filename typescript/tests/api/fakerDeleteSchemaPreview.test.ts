// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("faker_delete_schema_preview.delete_preview_data_container_faker_schema", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"crd_present":false,"downstream":[{"kind":"sample","name":"sample"}],"fqn":"sample","short_name":"sample","warnings":[{"message":"sample","severity":"warning"}]}',
  });
  await client.fakerDeleteSchemaPreview.deletePreviewDataContainerFakerSchema(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6/delete-preview",
  ]);
});
