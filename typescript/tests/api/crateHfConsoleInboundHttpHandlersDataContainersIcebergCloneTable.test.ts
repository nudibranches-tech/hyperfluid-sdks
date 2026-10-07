// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CloneIcebergTableRequestBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table.tables_clone_data_container_iceberg", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable.tablesCloneDataContainerIceberg(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CloneIcebergTableRequestBodySerializer.parse(
      parseJson(
        '{"source_schema_name":"sample","source_table_name":"sample","target_schema_name":"sample","target_table_name":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/clone",
  ]);
});
