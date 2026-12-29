// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("buckets.archive_operations.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.buckets.archiveOperations.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations",
  ]);
});

test("buckets.archive_operations.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.buckets.archiveOperations.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("buckets.archive_operations.download", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"expires_in_seconds":-9007199254740993,"url":"sample"}',
  });
  await client.buckets.archiveOperations.download(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/download",
  ]);
});
