// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateWorkstationTemplateRequestSerializer,
  UpdateWorkstationTemplateRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("workstation_templates.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}]',
  });
  await client.workstationTemplates.list();
  assert.deepEqual(requests, ["GET /api/workstation-templates"]);
});

test("workstation_templates.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}',
  });
  await client.workstationTemplates.create(
    CreateWorkstationTemplateRequestSerializer.parse(
      parseJson(
        '{"baseImage":"sample","displayName":"sample","organizationId":"00000000-0000-0000-0000-000000000000","scope":"user","version":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/workstation-templates"]);
});

test("workstation_templates.list_vetted_bases", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"image":"sample"}]',
  });
  await client.workstationTemplates.listVettedBases();
  assert.deepEqual(requests, ["GET /api/workstation-templates/vetted-bases"]);
});

test("workstation_templates.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}',
  });
  await client.workstationTemplates.retrieve("name");
  assert.deepEqual(requests, ["GET /api/workstation-templates/name"]);
});

test("workstation_templates.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}',
  });
  await client.workstationTemplates.update(
    "name",
    UpdateWorkstationTemplateRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, ["PUT /api/workstation-templates/name"]);
});

test("workstation_templates.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.workstationTemplates.delete("name");
  assert.deepEqual(requests, ["DELETE /api/workstation-templates/name"]);
});
