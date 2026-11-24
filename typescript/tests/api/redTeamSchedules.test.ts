// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateRedTeamScheduleRequestSerializer,
  UpdateRedTeamScheduleRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("red_team.schedules.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","cron":"sample","enabled":true,"harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owned_by":"00000000-0000-0000-0000-000000000000","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","scope_paths":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.redTeam.schedules.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules",
  ]);
});

test("red_team.schedules.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","cron":"sample","enabled":true,"harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owned_by":"00000000-0000-0000-0000-000000000000","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","scope_paths":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.redTeam.schedules.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateRedTeamScheduleRequestSerializer.parse(
      parseJson(
        '{"cron":"sample","profile":"standard","repository_id":"00000000-0000-0000-0000-000000000000"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules",
  ]);
});

test("red_team.schedules.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","cron":"sample","enabled":true,"harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owned_by":"00000000-0000-0000-0000-000000000000","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","scope_paths":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.redTeam.schedules.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateRedTeamScheduleRequestSerializer.parse(
      parseJson('{"cron":"sample","enabled":false,"profile":"quick"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("red_team.schedules.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.redTeam.schedules.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
