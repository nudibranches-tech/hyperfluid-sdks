// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, ArgocdChangeRevisionRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("argo_cd.applications.revisions.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_sync":{"prune":true,"self_heal":true,"state":"manual"},"container_apps":[{"name":"sample"}],"health":"healthy","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"oci","multi_source":true,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":true}',
  });
  await client.argoCd.applications.revisions.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app",
    ArgocdChangeRevisionRequestSerializer.parse(parseJson('{"revision":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revision",
  ]);
});

test("argo_cd.applications.revisions.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branches":["sample"],"current":"sample","kind":"helm","listable":true,"tags":["sample"],"versions":["sample"]}',
  });
  await client.argoCd.applications.revisions.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "app"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revisions",
  ]);
});
