// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, UpdateRedTeamSettingsRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("red_team.settings.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"external_models":["sample"]}',
  });
  await client.redTeam.settings.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/settings",
  ]);
});

test("red_team.settings.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"external_models":["sample"]}',
  });
  await client.redTeam.settings.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateRedTeamSettingsRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/settings",
  ]);
});
