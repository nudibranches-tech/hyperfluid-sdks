// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  LinkForgejoCredentialRequestSerializer,
  PreviewImageSourceRequestSerializer,
  TestGitCredentialRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("container_apps_git_source.harbors.container_apps.image_source_forgejo_credential", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"credential":"sample","replaced":true,"username":"sample"}',
  });
  await client.containerAppsGitSource.harbors.containerApps.imageSourceForgejoCredential(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    LinkForgejoCredentialRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/forgejo-credential",
  ]);
});

test("container_apps_git_source.harbors.container_apps.preview_image_source", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"containers":["sample"],"ok":true}',
  });
  await client.containerAppsGitSource.harbors.containerApps.previewImageSource(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PreviewImageSourceRequestSerializer.parse(
      parseJson(
        '{"source":{"credential":{"name":"sample","type":"controlplane"},"provider":"github","repository":"sample"}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/preview",
  ]);
});

test("container_apps_git_source.harbors.container_apps.test_git_credential", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ok":true,"truncated":true}',
  });
  await client.containerAppsGitSource.harbors.containerApps.testGitCredential(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    TestGitCredentialRequestSerializer.parse(
      parseJson('{"credential":"sample","provider":"gitlab"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/test-credential",
  ]);
});
