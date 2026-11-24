// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateServiceLinkRequestBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("service_links.retrieve_organization_harbor_environment_map", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"links":[{"consumer":{"kind":"Trino","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":123456789,"protocol":"sample"}],"ready":false,"target":{"kind":"HfKeyValueCache","name":"sample"},"target_port_names":["sample"]}],"services":[{"exposed":false,"kind":"Pipeline","name":"sample"}]}',
  });
  await client.serviceLinks.retrieveOrganizationHarborEnvironmentMap(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/environment-map",
  ]);
});

test("service_links.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"consumer":{"kind":"DevWorkstation","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":-2147483648,"protocol":"sample"}],"ready":false,"target":{"kind":"HfRabbitMq","name":"sample"},"target_port_names":["sample"]}]',
  });
  await client.serviceLinks.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links",
  ]);
});

test("service_links.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"consumer":{"kind":"DevWorkstation","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":-2147483648,"protocol":"sample"}],"ready":false,"target":{"kind":"HfRabbitMq","name":"sample"},"target_port_names":["sample"]}',
  });
  await client.serviceLinks.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateServiceLinkRequestBodySerializer.parse(
      parseJson(
        '{"consumer":{"kind":"DevWorkstation","name":"sample"},"target":{"kind":"HfRabbitMq","name":"sample"}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links",
  ]);
});

test("service_links.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.serviceLinks.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links/name",
  ]);
});
