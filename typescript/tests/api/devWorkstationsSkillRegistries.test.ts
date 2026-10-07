// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateSkillRegistryRequestSerializer,
  UpdateSkillRegistryRequestSerializer,
  CreateSkillRequestSerializer,
  UpdateSkillRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_skill_registries.list_dev_harbor_skill_registries", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"auto_attach":false,"has_root_doc":true,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"harbor","skill_count":9007199254740993}]',
  });
  await client.devWorkstationsSkillRegistries.listDevHarborSkillRegistries(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries",
  ]);
});

test("dev_workstations_skill_registries.create_dev_harbor_skill_registry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}',
  });
  await client.devWorkstationsSkillRegistries.createDevHarborSkillRegistry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSkillRegistryRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries",
  ]);
});

test("dev_workstations_skill_registries.retrieve_dev_harbor_skill_registry_platform", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}',
  });
  await client.devWorkstationsSkillRegistries.retrieveDevHarborSkillRegistryPlatform(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/platform/name",
  ]);
});

test("dev_workstations_skill_registries.retrieve_dev_harbor_skill_registry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}',
  });
  await client.devWorkstationsSkillRegistries.retrieveDevHarborSkillRegistry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dev_workstations_skill_registries.delete_dev_harbor_skill_registry", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsSkillRegistries.deleteDevHarborSkillRegistry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dev_workstations_skill_registries.update_dev_harbor_skill_registry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}',
  });
  await client.devWorkstationsSkillRegistries.updateDevHarborSkillRegistry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateSkillRegistryRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dev_workstations_skill_registries.create_dev_harbor_skill_registry_skill", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"content":"sample","name":"sample"}',
  });
  await client.devWorkstationsSkillRegistries.createDevHarborSkillRegistrySkill(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSkillRequestSerializer.parse(parseJson('{"content":"sample","name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills",
  ]);
});

test("dev_workstations_skill_registries.delete_dev_harbor_skill_registry_skill", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsSkillRegistries.deleteDevHarborSkillRegistrySkill(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dev_workstations_skill_registries.update_dev_harbor_skill_registry_skill", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"content":"sample","name":"sample"}',
  });
  await client.devWorkstationsSkillRegistries.updateDevHarborSkillRegistrySkill(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateSkillRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
