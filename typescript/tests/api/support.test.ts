// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateSupportTicketRequestSerializer,
  CreateSupportMessageRequestSerializer,
  UpdateTicketStatusRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("support.list_tickets", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.support.listTickets("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets",
  ]);
});

test("support.create_ticket", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.support.createTicket(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSupportTicketRequestSerializer.parse(
      parseJson('{"body_markdown":"sample","subject":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets",
  ]);
});

test("support.retrieve_ticket", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.support.retrieveTicket(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("support.list_ticket_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"actor_display":"sample","actor_kind":"org_user","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kind":"sample"}]',
  });
  await client.support.listTicketEvents(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
  ]);
});

test("support.list_ticket_messages", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]',
  });
  await client.support.listTicketMessages(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages",
  ]);
});

test("support.create_ticket_message", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.support.createTicketMessage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSupportMessageRequestSerializer.parse(parseJson('{"body_markdown":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages",
  ]);
});

test("support.status_ticket", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.support.statusTicket(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateTicketStatusRequestSerializer.parse(parseJson('{"status":"open"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/status",
  ]);
});
