// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("inventory.retrieve_organization_overview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attention":[{"id":"sample","kind":"nextflow","name":"sample","status":"running"}],"attention_total":9007199254740993,"counts":[{"failing":9007199254740993,"in_progress":9007199254740993,"kind":"forgejo_runner","running":9007199254740993,"stopped":-9007199254740993,"unknown":-9007199254740993}],"created_this_week":9007199254740993,"environments":[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}],"organization_has_environments":true,"recent":[{"at":"2024-03-15T10:30:45.123+02:00","id":"sample","kind":"compute_dock","name":"sample"}]}',
  });
  await client.inventory.retrieveOrganizationOverview(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview",
  ]);
});

test("inventory.list_organization_resources", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"id":"sample","kind":"pipeline","name":"sample","owner_is_me":true,"status":"failing"}],"kinds":["container_app"],"page":-9007199254740993,"per_page":9007199254740993,"total":-9007199254740993}',
  });
  await client.inventory.listOrganizationResources(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources",
  ]);
});
