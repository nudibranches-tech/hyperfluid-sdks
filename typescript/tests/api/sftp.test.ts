// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateSftpAccountRequestSerializer,
  PatchSftpAccountRequestSerializer,
  SftpKeyInputSerializer,
  PatchSftpSettingsRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("sftp.list_harbor_sftp_accounts", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.sftp.listHarborSftpAccounts("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts",
  ]);
});

test("sftp.create_harbor_sftp_account", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.sftp.createHarborSftpAccount(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSftpAccountRequestSerializer.parse(
      parseJson(
        '{"access":"read_only","authorized_keys":[{"public_key":"sample"}],"bucket":"sample","login":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts",
  ]);
});

test("sftp.retrieve_harbor_sftp_account", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.sftp.retrieveHarborSftpAccount(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("sftp.delete_harbor_sftp_account", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.sftp.deleteHarborSftpAccount(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("sftp.update_harbor_sftp_account", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.sftp.updateHarborSftpAccount(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchSftpAccountRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("sftp.create_harbor_sftp_account_key", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","fingerprint":"sample","id":"00000000-0000-0000-0000-000000000000","key_type":"sample","public_key":"sample"}',
  });
  await client.sftp.createHarborSftpAccountKey(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SftpKeyInputSerializer.parse(parseJson('{"public_key":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys",
  ]);
});

test("sftp.delete_harbor_sftp_account_key", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.sftp.deleteHarborSftpAccountKey(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("sftp.list_harbor_sftp_buckets", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"bucket":"sample","source_restrictions_enforceable":false,"zone_id":"sample"}]',
  });
  await client.sftp.listHarborSftpBuckets("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-buckets",
  ]);
});

test("sftp.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"public_exposure_available":false,"zones":[{"conditions":[{"status":"sample","type":"sample"}],"downloads_need_small_reads":false,"enabled":true,"host_key_fingerprints":["sample"],"host_keys_scannable":true,"source_restrictions_enforceable":false,"zone_id":"sample"}]}',
  });
  await client.sftp.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp",
  ]);
});

test("sftp.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"public_exposure_available":false,"zones":[{"conditions":[{"status":"sample","type":"sample"}],"downloads_need_small_reads":false,"enabled":true,"host_key_fingerprints":["sample"],"host_keys_scannable":true,"source_restrictions_enforceable":false,"zone_id":"sample"}]}',
  });
  await client.sftp.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchSftpSettingsRequestSerializer.parse(parseJson('{"exposure":"tcp_route"}'))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp",
  ]);
});
