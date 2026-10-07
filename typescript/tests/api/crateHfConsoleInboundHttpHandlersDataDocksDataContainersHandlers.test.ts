// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers.list_data_dock_data_containers", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample"}]',
  });
  await client.crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers.listDataDockDataContainers(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-containers",
  ]);
});
