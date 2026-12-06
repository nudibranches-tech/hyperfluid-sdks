// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateLogInvestigationRequestSerializer,
  LogInvestigationFeedbackRequestSerializer,
  FollowUpLogInvestigationRequestSerializer,
  SteerLogInvestigationRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("log_investigations.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"waiting_for_session","steps_total":123456789,"subject":{"id":"sample","kind":"sample","name":"sample"}}]',
  });
  await client.logInvestigations.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations",
  ]);
});

test("log_investigations.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","elapsed_ms":9007199254740993,"events":[{"kind":"run_status","elapsed_ms":9007199254740993,"status":"paused","step":-2147483648,"steps_max":-123456789,"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","lines":[{"message":"sample","ts":"2024-03-15T10:30:45.123+02:00"}],"masked":{"by_kind":{"alpha":2147483647},"total":2147483647},"model":"sample","status":"finished","step":-123456789,"steps_max":-2147483648,"subject":{"id":"sample","kind":"sample","name":"sample"},"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789,"view":{"end":"2023-12-31T23:59:59.999-05:30","start":"2023-12-31T23:59:59.999-05:30"}}',
  });
  await client.logInvestigations.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateLogInvestigationRequestSerializer.parse(
      parseJson(
        '{"lines":[{"message":"sample","ts":"2023-12-31T23:59:59.999-05:30"}],"subject":{"kind":"container_app","id":"00000000-0000-0000-0000-000000000000"},"view":{"end":"2024-03-15T10:30:45.123+02:00","start":"2023-12-31T23:59:59.999-05:30"}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations",
  ]);
});

test("log_investigations.delete_all", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"deleted":-9007199254740993}',
  });
  await client.logInvestigations.deleteAll("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations",
  ]);
});

test("log_investigations.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","elapsed_ms":9007199254740993,"events":[{"kind":"run_status","elapsed_ms":9007199254740993,"status":"paused","step":-2147483648,"steps_max":-123456789,"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","lines":[{"message":"sample","ts":"2024-03-15T10:30:45.123+02:00"}],"masked":{"by_kind":{"alpha":2147483647},"total":2147483647},"model":"sample","status":"finished","step":-123456789,"steps_max":-2147483648,"subject":{"id":"sample","kind":"sample","name":"sample"},"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789,"view":{"end":"2023-12-31T23:59:59.999-05:30","start":"2023-12-31T23:59:59.999-05:30"}}',
  });
  await client.logInvestigations.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("log_investigations.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.logInvestigations.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("log_investigations.credential", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.logInvestigations.credential(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/credential",
  ]);
});

test("log_investigations.list_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: 'data: {"kind":"run_status","elapsed_ms":-9007199254740993,"status":"finished","step":2147483647,"steps_max":-123456789,"tokens_max":9007199254740993,"tokens_used":-9007199254740993,"turn":2147483647}\n\n',
  });
  for await (const event of await client.logInvestigations.listEvents(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
  ]);
});

test("log_investigations.feedback", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.logInvestigations.feedback(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    LogInvestigationFeedbackRequestSerializer.parse(parseJson('{"useful":false}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/feedback",
  ]);
});

test("log_investigations.create_follow_up", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.logInvestigations.createFollowUp(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    FollowUpLogInvestigationRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/follow-ups",
  ]);
});

test("log_investigations.steer", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.logInvestigations.steer(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SteerLogInvestigationRequestSerializer.parse(parseJson('{"message":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/steer",
  ]);
});

test("log_investigations.stop", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.logInvestigations.stop(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop",
  ]);
});
