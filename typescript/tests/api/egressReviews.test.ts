// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  AcceptEgressItemRequestSerializer,
  EscalateEgressItemRequestSerializer,
  RefuseEgressItemRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("egress.reviews.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"harbor_id":"sample","harbor_slug":"sample","item":{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"},"list_name":"sample"}]',
  });
  await client.egress.reviews.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews",
  ]);
});

test("egress.reviews.accept", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}',
  });
  await client.egress.reviews.accept(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name",
    "item_key",
    AcceptEgressItemRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/accept",
  ]);
});

test("egress.reviews.escalate", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}',
  });
  await client.egress.reviews.escalate(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name",
    "item_key",
    EscalateEgressItemRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/escalate",
  ]);
});

test("egress.reviews.refuse", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}',
  });
  await client.egress.reviews.refuse(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name",
    "item_key",
    RefuseEgressItemRequestSerializer.parse(parseJson('{"comment":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/refuse",
  ]);
});
