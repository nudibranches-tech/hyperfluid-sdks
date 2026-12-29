// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateSupportTicketRequestSerializer,
  UpdateTicketStatusRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("support.tickets.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":"normal","reference":"sample","status":"pending_customer","subject":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.support.tickets.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets",
  ]);
});

test("support.tickets.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":"normal","reference":"sample","status":"pending_customer","subject":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.support.tickets.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSupportTicketRequestSerializer.parse(
      parseJson('{"body_markdown":"sample","subject":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets",
  ]);
});

test("support.tickets.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":"normal","reference":"sample","status":"pending_customer","subject":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.support.tickets.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("support.tickets.list_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"actor_display":"sample","actor_kind":"org_user","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kind":"sample"}]',
  });
  await client.support.tickets.listEvents(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
  ]);
});

test("support.tickets.status", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":"normal","reference":"sample","status":"pending_customer","subject":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.support.tickets.status(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateTicketStatusRequestSerializer.parse(parseJson('{"status":"open"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/status",
  ]);
});
