// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, IssueS3KeyRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("s3_long_lived_keys.s3_keys.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"access_key_id":"sample","active":true,"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_generated":false,"is_platform_managed":true,"key_epoch":-123456789,"permissions":["sample"],"scopes":["sample"],"subject":"sample","tenant":"sample"}]',
  });
  await client.s3LongLivedKeys.s3Keys.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys",
  ]);
});

test("s3_long_lived_keys.s3_keys.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access_key_id":"sample","endpoint":"sample","id":"00000000-0000-0000-0000-000000000000","key_epoch":123456789,"region":"sample","secret_access_key":"sample","tenant":"sample"}',
  });
  await client.s3LongLivedKeys.s3Keys.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    IssueS3KeyRequestSerializer.parse(
      parseJson('{"service_account_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys",
  ]);
});

test("s3_long_lived_keys.s3_keys.revoke", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also_revoked":["sample"],"effective_within_seconds":123456789,"id":"00000000-0000-0000-0000-000000000000","revoked_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.s3LongLivedKeys.s3Keys.revoke(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
