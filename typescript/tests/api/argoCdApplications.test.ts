// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  ArgocdPauseRequestSerializer,
  ArgocdRefreshRequestSerializer,
  ArgocdResumeRequestSerializer,
  ArgocdSyncRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("argo_cd.applications.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connection":{"host":"sample","project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"ui_base_url":"sample"},"counters":{"failing":-123456789,"out_of_sync":-123456789,"paused":-123456789,"synced":123456789,"total":2147483647},"items":[{"auto_sync":{"prune":false,"self_heal":true,"state":"manual"},"container_apps":[{"name":"sample"}],"health":"progressing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample"}]}',
  });
  await client.argoCd.applications.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications",
  ]);
});

test("argo_cd.applications.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_sync":{"prune":true,"self_heal":true,"state":"manual"},"container_apps":[{"name":"sample"}],"health":"healthy","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"oci","multi_source":true,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":true}',
  });
  await client.argoCd.applications.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app",
  ]);
});

test("argo_cd.applications.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.argoCd.applications.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app",
  ]);
});

test("argo_cd.applications.retrieve_diff", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"changes":[{"path_segments":["sample"]}],"group":"sample","kind":"sample","name":"sample","namespace":"sample","secret":true,"truncated":false}],"truncated":true}',
  });
  await client.argoCd.applications.retrieveDiff(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/diff",
  ]);
});

test("argo_cd.applications.pause", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_sync":{"prune":true,"self_heal":true,"state":"manual"},"container_apps":[{"name":"sample"}],"health":"healthy","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"oci","multi_source":true,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":true}',
  });
  await client.argoCd.applications.pause(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app",
    ArgocdPauseRequestSerializer.parse(parseJson('{"reason":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/pause",
  ]);
});

test("argo_cd.applications.refresh", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.argoCd.applications.refresh(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app",
    ArgocdRefreshRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/refresh",
  ]);
});

test("argo_cd.applications.resume", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_sync":{"prune":true,"self_heal":true,"state":"manual"},"container_apps":[{"name":"sample"}],"health":"healthy","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"oci","multi_source":true,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":true}',
  });
  await client.argoCd.applications.resume(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app",
    ArgocdResumeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/resume",
  ]);
});

test("argo_cd.applications.sync", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_sync":{"prune":true,"self_heal":true,"state":"manual"},"container_apps":[{"name":"sample"}],"health":"healthy","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"oci","multi_source":true,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":true}',
  });
  await client.argoCd.applications.sync(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app",
    ArgocdSyncRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/sync",
  ]);
});
