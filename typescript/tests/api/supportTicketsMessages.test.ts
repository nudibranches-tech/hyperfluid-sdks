// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateSupportMessageRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("support.tickets.messages.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]',
  });
  await client.support.tickets.messages.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages",
  ]);
});

test("support.tickets.messages.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.support.tickets.messages.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSupportMessageRequestSerializer.parse(parseJson('{"body_markdown":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages",
  ]);
});
