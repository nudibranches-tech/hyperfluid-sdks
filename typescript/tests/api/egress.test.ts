// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SetOrganizationEgressRequestSerializer,
  AcceptEgressOfferRequestSerializer,
  SetHarborEgressRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("egress.get_organization_egress", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}',
  });
  await client.egress.getOrganizationEgress("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress",
  ]);
});

test("egress.set_organization_egress", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}',
  });
  await client.egress.setOrganizationEgress(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetOrganizationEgressRequestSerializer.parse(parseJson('{"follows_platform":true}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress",
  ]);
});

test("egress.retrieve_explain", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"destination":"sample","verdict":"allowed"}',
  });
  await client.egress.retrieveExplain("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/explain",
  ]);
});

test("egress.retrieve_mode", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"tenant_mode":"Audit"}',
  });
  await client.egress.retrieveMode("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/mode",
  ]);
});

test("egress.accept_offer", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}',
  });
  await client.egress.acceptOffer(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "platform_rule",
    AcceptEgressOfferRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/offers/platform_rule/accept",
  ]);
});

test("egress.get_harbor_egress", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"follows_organization":false,"items":[{"applied":false,"destination":"sample","rule":{},"source":"organization_entry"}],"list_missing":false,"lists":[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"expired"}],"name":"sample","resource_version":"sample"}],"not_covered":[{"rule":{}}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]}}',
  });
  await client.egress.getHarborEgress(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress",
  ]);
});

test("egress.set_harbor_egress", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"follows_organization":false,"items":[{"applied":false,"destination":"sample","rule":{},"source":"organization_entry"}],"list_missing":false,"lists":[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"expired"}],"name":"sample","resource_version":"sample"}],"not_covered":[{"rule":{}}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]}}',
  });
  await client.egress.setHarborEgress(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetHarborEgressRequestSerializer.parse(parseJson('{"follows_organization":true}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress",
  ]);
});

test("egress.list_dropped", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"count":-9007199254740993,"destination":"sample","kind":"sample","last_seen":"sample"}]',
  });
  await client.egress.listDropped(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/dropped",
  ]);
});

test("egress.list_managers", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"display_name":"sample","kind":"sample"}]',
  });
  await client.egress.listManagers(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/managers",
  ]);
});
