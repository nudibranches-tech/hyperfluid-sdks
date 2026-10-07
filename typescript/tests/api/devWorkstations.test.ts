// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateDevWorkstationRequestSerializer,
  UpdateDevWorkstationRequestSerializer,
  UpdateDevWorkstationNetworkRequestSerializer,
  UpdateWorkstationSkillRegistriesRequestSerializer,
  RenameTerminalRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations.list_dev_workstations", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}]',
  });
  await client.devWorkstations.listDevWorkstations();
  assert.deepEqual(requests, ["GET /api/dev/workstations"]);
});

test("dev_workstations.create_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}',
  });
  await client.devWorkstations.createDevWorkstation(
    CreateDevWorkstationRequestSerializer.parse(
      parseJson(
        '{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","repo_url":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/dev/workstations"]);
});

test("dev_workstations.retrieve_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}',
  });
  await client.devWorkstations.retrieveDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dev_workstations.delete_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstations.deleteDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dev_workstations.update_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}',
  });
  await client.devWorkstations.updateDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDevWorkstationRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("dev_workstations.retrieve_dev_workstation_egress", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_fqdns":["sample"],"network":{"allowlists":["sample"],"egress_profile":"sample","extra_fqdns":["sample"],"llm_providers":["sample"]},"pending":false}',
  });
  await client.devWorkstations.retrieveDevWorkstationEgress(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress",
  ]);
});

test("dev_workstations.update_dev_workstation_network", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_fqdns":["sample"],"network":{"allowlists":["sample"],"egress_profile":"sample","extra_fqdns":["sample"],"llm_providers":["sample"]},"pending":false}',
  });
  await client.devWorkstations.updateDevWorkstationNetwork(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDevWorkstationNetworkRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/network",
  ]);
});

test("dev_workstations.list_dev_workstation_skill_registries", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"skill_registries":[{"name":"sample"}]}',
  });
  await client.devWorkstations.listDevWorkstationSkillRegistries(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries",
  ]);
});

test("dev_workstations.update_dev_workstation_skill_registries", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"skill_registries":[{"name":"sample"}]}',
  });
  await client.devWorkstations.updateDevWorkstationSkillRegistries(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateWorkstationSkillRegistriesRequestSerializer.parse(
      parseJson('{"skill_registries":[{"name":"sample"}]}')
    )
  );
  assert.deepEqual(requests, [
    "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries",
  ]);
});

test("dev_workstations.list_dev_workstation_terminals", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '["sample"]',
  });
  await client.devWorkstations.listDevWorkstationTerminals(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals",
  ]);
});

test("dev_workstations.delete_dev_workstation_terminal", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstations.deleteDevWorkstationTerminal(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name",
  ]);
});

test("dev_workstations.update_dev_workstation_terminal", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '["sample"]',
  });
  await client.devWorkstations.updateDevWorkstationTerminal(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    RenameTerminalRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name",
  ]);
});
