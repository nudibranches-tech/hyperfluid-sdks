// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("buckets.objects.versions.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"common_prefixes":["sample"],"is_truncated":true,"prefix":"sample","versions":[{"is_delete_marker":true,"is_latest":true,"key":"sample","last_modified":"sample","version_id":"sample"}]}',
  });
  await client.buckets.objects.versions.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects/versions",
  ]);
});
