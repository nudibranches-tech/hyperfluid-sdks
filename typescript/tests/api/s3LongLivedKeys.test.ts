// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, IssueScopedS3KeyRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("s3_long_lived_keys.create_harbor_scoped_s3_key", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access_key_id":"sample","endpoint":"sample","id":"00000000-0000-0000-0000-000000000000","key_epoch":123456789,"permissions":["sample"],"region":"sample","scopes":["sample"],"secret_access_key":"sample","service_account_client_id":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","tenant":"sample"}',
  });
  await client.s3LongLivedKeys.createHarborScopedS3Key(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    IssueScopedS3KeyRequestSerializer.parse(
      parseJson('{"permissions":["sample"],"scopes":[{"bucket":"sample"}]}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/scoped-s3-keys",
  ]);
});
