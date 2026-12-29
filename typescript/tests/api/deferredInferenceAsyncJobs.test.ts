// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("deferred_inference.async_jobs.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"api_key_id":"00000000-0000-0000-0000-000000000000","cancelled_items":2147483647,"completed_items":-2147483648,"completion_window_secs":123456789,"created_at":"2024-03-15T10:30:45.123+02:00","data_tags":["sample"],"endpoint":"sample","expired_items":-2147483648,"expires_at":"2023-12-31T23:59:59.999-05:30","failed_items":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","input_tokens":9007199254740993,"kind":"request","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","output_tokens":9007199254740993,"public_id":"sample","required_certifications":["sample"],"run_window":"any","site":"sample","state":"finalizing","total_items":123456789,"validation_errors":[{"code":"sample","message":"sample"}]}],"has_more":true}',
  });
  await client.deferredInference.asyncJobs.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-jobs",
  ]);
});

test("deferred_inference.async_jobs.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_key_id":"00000000-0000-0000-0000-000000000000","cancelled_items":123456789,"completed_items":-2147483648,"completion_window_secs":2147483647,"created_at":"2023-12-31T23:59:59.999-05:30","data_tags":["sample"],"endpoint":"sample","expired_items":2147483647,"expires_at":"2023-12-31T23:59:59.999-05:30","failed_items":-2147483648,"id":"00000000-0000-0000-0000-000000000000","input_tokens":9007199254740993,"kind":"request","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","output_tokens":-9007199254740993,"public_id":"sample","required_certifications":["sample"],"run_window":"off_peak","site":"sample","state":"cancelling","total_items":-2147483648,"validation_errors":[{"code":"sample","message":"sample"}]}',
  });
  await client.deferredInference.asyncJobs.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-jobs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("deferred_inference.async_jobs.cancel", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_key_id":"00000000-0000-0000-0000-000000000000","cancelled_items":123456789,"completed_items":-2147483648,"completion_window_secs":2147483647,"created_at":"2023-12-31T23:59:59.999-05:30","data_tags":["sample"],"endpoint":"sample","expired_items":2147483647,"expires_at":"2023-12-31T23:59:59.999-05:30","failed_items":-2147483648,"id":"00000000-0000-0000-0000-000000000000","input_tokens":9007199254740993,"kind":"request","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","output_tokens":-9007199254740993,"public_id":"sample","required_certifications":["sample"],"run_window":"off_peak","site":"sample","state":"cancelling","total_items":-2147483648,"validation_errors":[{"code":"sample","message":"sample"}]}',
  });
  await client.deferredInference.asyncJobs.cancel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-jobs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
  ]);
});
