// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateDataDockInternetExposureRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("super_internet_exposure_handlers.retrieve_data_dock_internet_exposure", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"desired_exposed":false,"state":"exposed"}',
  });
  await client.superInternetExposureHandlers.retrieveDataDockInternetExposure(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure",
  ]);
});

test("super_internet_exposure_handlers.update_data_dock_internet_exposure", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.superInternetExposureHandlers.updateDataDockInternetExposure(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDataDockInternetExposureRequestBodySerializer.parse(
      parseJson('{"expose_to_internet":false}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure",
  ]);
});
