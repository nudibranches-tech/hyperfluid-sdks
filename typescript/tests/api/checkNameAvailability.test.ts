// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("check_name_availability.check_harbor_name_available", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false}',
  });
  await client.checkNameAvailability.checkHarborNameAvailable(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/name/available",
  ]);
});
