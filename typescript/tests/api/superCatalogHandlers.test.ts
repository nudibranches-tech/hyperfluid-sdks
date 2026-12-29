// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateDataDockCatalogRequestSerializer,
  PatchDataDockCatalogRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("super_catalog_handlers.list_data_dock_catalogs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"kind":"sample","name":"sample"}]',
  });
  await client.superCatalogHandlers.listDataDockCatalogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs",
  ]);
});

test("super_catalog_handlers.create_data_dock_catalog", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catalog_name":"sample","data_dock_slug":"sample"}',
  });
  await client.superCatalogHandlers.createDataDockCatalog(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateDataDockCatalogRequestSerializer.parse(
      parseJson('{"kind":"Tpcds","name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs",
  ]);
});

test("super_catalog_handlers.delete_data_dock_catalog", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.superCatalogHandlers.deleteDataDockCatalog(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "catalog_name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name",
  ]);
});

test("super_catalog_handlers.update_data_dock_catalog", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"kind":"sample","name":"sample"}',
  });
  await client.superCatalogHandlers.updateDataDockCatalog(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "catalog_name",
    PatchDataDockCatalogRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name",
  ]);
});
