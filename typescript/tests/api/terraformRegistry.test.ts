// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("terraform_registry.list_provider_versions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"versions":[{"platforms":[{"arch":"sample","os":"sample"}],"protocols":["sample"],"version":"sample"}]}',
  });
  await client.terraformRegistry.listProviderVersions("namespace", "provider_type");
  assert.deepEqual(requests, ["GET /v1/providers/namespace/provider_type/versions"]);
});
