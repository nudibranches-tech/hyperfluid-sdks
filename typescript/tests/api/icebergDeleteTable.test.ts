// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("iceberg_delete_table.delete_data_container_iceberg_schema_table", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.icebergDeleteTable.deleteDataContainerIcebergSchemaTable(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "schema_name",
    "table_name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/schema_name/tables/table_name",
  ]);
});
