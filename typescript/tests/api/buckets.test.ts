// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateHfBucketRequestSerializer,
  PatchHfBucketRequestSerializer,
  ArchiveExportRequestSerializer,
  ArchiveImportRequestSerializer,
  AbortMultipartUploadRequestSerializer,
  CompleteMultipartUploadRequestSerializer,
  PrepareArchiveImportRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("buckets.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}]',
  });
  await client.buckets.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets",
  ]);
});

test("buckets.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}',
  });
  await client.buckets.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateHfBucketRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets",
  ]);
});

test("buckets.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"sample","freeze_writes":true,"harbor_name":"sample","name":"sample","quota_is_default":false,"ready":true,"region":"sample","s3_gateway_enabled":true,"zone_id":"sample"}',
  });
  await client.buckets.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6", "bucket_name");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name",
  ]);
});

test("buckets.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.buckets.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6", "bucket_name");
  assert.deepEqual(requests, [
    "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name",
  ]);
});

test("buckets.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}',
  });
  await client.buckets.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    PatchHfBucketRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name",
  ]);
});

test("buckets.archive_export", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.buckets.archiveExport(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    ArchiveExportRequestSerializer.parse(
      parseJson('{"destination_bucket_name":"sample","destination_file_name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-export",
  ]);
});

test("buckets.archive_import", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.buckets.archiveImport(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    ArchiveImportRequestSerializer.parse(
      parseJson('{"destination_bucket_name":"sample","file_path":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import",
  ]);
});

test("buckets.archive_import_abort_multipart", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.buckets.archiveImportAbortMultipart(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    AbortMultipartUploadRequestSerializer.parse(
      parseJson('{"bucket":"sample","key":"sample","upload_id":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/abort-multipart",
  ]);
});

test("buckets.archive_import_complete_multipart", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.buckets.archiveImportCompleteMultipart(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    CompleteMultipartUploadRequestSerializer.parse(
      parseJson(
        '{"bucket":"sample","key":"sample","parts":[{"e_tag":"sample","part_number":-2147483648}],"upload_id":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/complete-multipart",
  ]);
});

test("buckets.archive_import_prepare", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"upload_type":"simple","file_path":"sample","upload_url":"sample"}',
  });
  await client.buckets.archiveImportPrepare(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    PrepareArchiveImportRequestSerializer.parse(
      parseJson(
        '{"destination_bucket_name":"sample","destination_file_name":"sample","file_size":9007199254740993}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/prepare",
  ]);
});

test("buckets.archive_operations", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.buckets.archiveOperations(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations",
  ]);
});

test("buckets.retrieve_archive_operation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.buckets.retrieveArchiveOperation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("buckets.download_archive_operation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"expires_in_seconds":-9007199254740993,"url":"sample"}',
  });
  await client.buckets.downloadArchiveOperation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/download",
  ]);
});

test("buckets.list_credentials", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access_key":"sample","endpoint":"sample","secret_key":"sample"}',
  });
  await client.buckets.listCredentials(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/credentials",
  ]);
});

test("buckets.list_objects", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"common_prefixes":["sample"],"is_truncated":false,"objects":[{"key":"sample","last_modified":"sample","size":9007199254740993}],"prefix":"sample"}',
  });
  await client.buckets.listObjects("3fa85f64-5717-4562-b3fc-2c963f66afa6", "bucket_name");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects",
  ]);
});
