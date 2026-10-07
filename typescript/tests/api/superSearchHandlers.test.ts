// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, DataDockSearchRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("super_search_handlers.search_data_dock", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"results":[{"record":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"score":-2.25,"sources":["sample"]}],"took_ms":9007199254740993,"total":-9007199254740993}',
  });
  await client.superSearchHandlers.searchDataDock(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DataDockSearchRequestSerializer.parse(
      parseJson(
        '{"catalog":"sample","columns":["sample"],"query":"sample","schema":"sample","table":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/search",
  ]);
});
