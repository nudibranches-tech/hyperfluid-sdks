// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateCatalogExposureRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("super_catalog_exposure_handlers.retrieve_data_dock_catalog_exposure", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"exposed_tables":-2147483648,"exposure_mode":"all","tables":[{"column_count":123456789,"exposed":false,"schema_name":"sample","table_name":"sample"}],"total_tables":123456789}',
  });
  await client.superCatalogExposureHandlers.retrieveDataDockCatalogExposure(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "catalog_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure",
  ]);
});

test("super_catalog_exposure_handlers.update_data_dock_catalog_exposure", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.superCatalogExposureHandlers.updateDataDockCatalogExposure(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "catalog_name",
    UpdateCatalogExposureRequestBodySerializer.parse(
      parseJson('{"exposure_mode":"selected"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure",
  ]);
});
