// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  DetachImageSourceRequestSerializer,
  SyncImageSourceRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("container_apps_git_source.container_apps.image_source.check", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"requested_at":"sample"}',
  });
  await client.containerAppsGitSource.containerApps.imageSource.check(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/check",
  ]);
});

test("container_apps_git_source.container_apps.image_source.detach", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.containerAppsGitSource.containerApps.imageSource.detach(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DetachImageSourceRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/detach",
  ]);
});

test("container_apps_git_source.container_apps.image_source.sync", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"requested_at":"sample"}',
  });
  await client.containerAppsGitSource.containerApps.imageSource.sync(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SyncImageSourceRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/sync",
  ]);
});

test("container_apps_git_source.container_apps.image_source.list_syncs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"attempts":-123456789,"first_seen_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"no_change","last_seen_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.containerAppsGitSource.containerApps.imageSource.listSyncs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/syncs",
  ]);
});
