// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("faker_delete_table.delete_data_container_faker_table", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.fakerDeleteTable.deleteDataContainerFakerTable(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
