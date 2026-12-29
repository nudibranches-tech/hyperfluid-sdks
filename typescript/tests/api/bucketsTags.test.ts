// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetBucketTagsRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("buckets.tags.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"managed":true}',
  });
  await client.buckets.tags.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    SetBucketTagsRequestSerializer.parse(
      parseJson('{"tags":[{"key":"sample","value":"sample"}]}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags",
  ]);
});

test("buckets.tags.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.buckets.tags.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6", "bucket_name");
  assert.deepEqual(requests, [
    "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags",
  ]);
});
