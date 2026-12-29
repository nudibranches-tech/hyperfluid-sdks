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
  SignArchivePartUrlsRequestSerializer,
  PrepareArchiveImportRequestSerializer,
  SetBucketLifecycleRequestSerializer,
  SetBucketObjectLockRequestSerializer,
  TransferObjectsRequestSerializer,
  SetBucketVersioningRequestSerializer,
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
    body: '{"config_applied":{"state":"pending"},"created_at":"sample","freeze_writes":false,"harbor_name":"sample","name":"sample","quota_is_default":true,"ready":false,"region":"sample","s3_gateway_enabled":true,"tags":{"managed":true},"zone_id":"sample"}',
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
    body: '{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.buckets.archiveExport(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    ArchiveExportRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-export",
  ]);
});

test("buckets.archive_import", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.buckets.archiveImport(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    ArchiveImportRequestSerializer.parse(parseJson('{"file_path":"sample"}'))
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
      parseJson('{"key":"sample","upload_id":"sample"}')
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
        '{"key":"sample","parts":[{"e_tag":"sample","part_number":-2147483648}],"upload_id":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/complete-multipart",
  ]);
});

test("buckets.archive_import_part_urls", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"part_urls":[{"part_number":-123456789,"upload_url":"sample"}]}',
  });
  await client.buckets.archiveImportPartUrls(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    SignArchivePartUrlsRequestSerializer.parse(
      parseJson(
        '{"part_numbers":[-2147483648],"upload_id":"sample","upload_operation_id":"00000000-0000-0000-0000-000000000000"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/part-urls",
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
      parseJson('{"destination_file_name":"sample","file_size":9007199254740993}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/prepare",
  ]);
});

test("buckets.delete_archive_import_upload", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.buckets.deleteArchiveImportUpload(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/uploads/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("buckets.archive_transit", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"max_source_bytes":9007199254740993,"max_upload_bytes":-9007199254740993,"retention_hours":123456789}',
  });
  await client.buckets.archiveTransit(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-transit",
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

test("buckets.retrieve_lifecycle", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"pending":true,"platform_abort_incomplete_multipart_days":-2147483648,"rules":[{"status":"disabled"}],"transition_classes":["sample"],"transition_minimum_object_size":"sample"}',
  });
  await client.buckets.retrieveLifecycle(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle",
  ]);
});

test("buckets.update_lifecycle", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"pending":true,"platform_abort_incomplete_multipart_days":-2147483648,"rules":[{"status":"disabled"}],"transition_classes":["sample"],"transition_minimum_object_size":"sample"}',
  });
  await client.buckets.updateLifecycle(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    SetBucketLifecycleRequestSerializer.parse(
      parseJson('{"rules":[{"status":"enabled"}]}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle",
  ]);
});

test("buckets.delete_lifecycle", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"pending":true,"platform_abort_incomplete_multipart_days":-2147483648,"rules":[{"status":"disabled"}],"transition_classes":["sample"],"transition_minimum_object_size":"sample"}',
  });
  await client.buckets.deleteLifecycle(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle",
  ]);
});

test("buckets.retrieve_object_lock", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"managed":false,"pending":true,"status":"not_enabled"}',
  });
  await client.buckets.retrieveObjectLock(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/object-lock",
  ]);
});

test("buckets.update_object_lock", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"managed":false,"pending":true,"status":"not_enabled"}',
  });
  await client.buckets.updateObjectLock(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    SetBucketObjectLockRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/object-lock",
  ]);
});

test("buckets.create_object_transfer", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.buckets.createObjectTransfer(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    TransferObjectsRequestSerializer.parse(
      parseJson(
        '{"destination_bucket_name":"sample","operation":"copy","selection":{"base_prefix":"sample"}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/object-transfers",
  ]);
});

test("buckets.retrieve_versioning", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"status":"unversioned"}',
  });
  await client.buckets.retrieveVersioning(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/versioning",
  ]);
});

test("buckets.update_versioning", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"status":"unversioned"}',
  });
  await client.buckets.updateVersioning(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "bucket_name",
    SetBucketVersioningRequestSerializer.parse(parseJson('{"status":"suspended"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/versioning",
  ]);
});
