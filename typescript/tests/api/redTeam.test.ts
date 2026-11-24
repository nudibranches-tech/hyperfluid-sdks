// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("red_team.get_red_team_environment_overview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"active_runs":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","open_findings":{"confirmed":123456789,"needs_validation":-2147483648,"rejected":123456789},"open_severities":{"critical":-2147483648,"high":-2147483648,"informational":2147483647,"low":123456789,"medium":-123456789},"repositories":-2147483648,"runs_this_month":2147483647}',
  });
  await client.redTeam.getRedTeamEnvironmentOverview(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/overview",
  ]);
});

test("red_team.get_red_team_organization_overview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"environments":[{"active_runs":-123456789,"harbor_id":"00000000-0000-0000-0000-000000000000","open_findings":{"confirmed":-2147483648,"needs_validation":-123456789,"rejected":-123456789},"open_severities":{"critical":123456789,"high":-123456789,"informational":-123456789,"low":-2147483648,"medium":2147483647},"repositories":-2147483648,"runs_this_month":123456789}]}',
  });
  await client.redTeam.getRedTeamOrganizationOverview(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/overview",
  ]);
});
