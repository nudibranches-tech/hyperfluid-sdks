// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateOrUpdateEgressAllowlistRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_egress_allowlists.list_dev_harbor_egress_allowlists", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"fqdns":["sample"],"name":"sample"}]',
  });
  await client.devWorkstationsEgressAllowlists.listDevHarborEgressAllowlists(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists",
  ]);
});

test("dev_workstations_egress_allowlists.create_dev_harbor_egress_allowlist", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"fqdns":["sample"],"name":"sample"}',
  });
  await client.devWorkstationsEgressAllowlists.createDevHarborEgressAllowlist(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateOrUpdateEgressAllowlistRequestSerializer.parse(
      parseJson('{"fqdns":["sample"]}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists",
  ]);
});

test("dev_workstations_egress_allowlists.retrieve_dev_harbor_egress_allowlist", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"fqdns":["sample"],"name":"sample"}',
  });
  await client.devWorkstationsEgressAllowlists.retrieveDevHarborEgressAllowlist(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name",
  ]);
});

test("dev_workstations_egress_allowlists.update_dev_harbor_egress_allowlist", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"fqdns":["sample"],"name":"sample"}',
  });
  await client.devWorkstationsEgressAllowlists.updateDevHarborEgressAllowlist(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    CreateOrUpdateEgressAllowlistRequestSerializer.parse(
      parseJson('{"fqdns":["sample"]}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name",
  ]);
});

test("dev_workstations_egress_allowlists.delete_dev_harbor_egress_allowlist", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsEgressAllowlists.deleteDevHarborEgressAllowlist(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name",
  ]);
});
