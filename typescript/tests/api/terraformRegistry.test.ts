// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("terraform_registry.retrieve_terraform", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"providers.v1":"sample"}',
  });
  await client.terraformRegistry.retrieveTerraform();
  assert.deepEqual(requests, ["GET /.well-known/terraform.json"]);
});

test("terraform_registry.download_artifact", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.terraformRegistry.downloadArtifact("version", "filename");
  assert.deepEqual(requests, ["GET /downloads/terraform-provider/version/filename"]);
});

test("terraform_registry.list_provider_versions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"versions":[{"platforms":[{"arch":"sample","os":"sample"}],"protocols":["sample"],"version":"sample"}]}',
  });
  await client.terraformRegistry.listProviderVersions("namespace", "provider_type");
  assert.deepEqual(requests, ["GET /v1/providers/namespace/provider_type/versions"]);
});

test("terraform_registry.download", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"arch":"sample","download_url":"sample","filename":"sample","os":"sample","protocols":["sample"],"shasum":"sample","shasums_signature_url":"sample","shasums_url":"sample","signing_keys":{"gpg_public_keys":[{"ascii_armor":"sample","key_id":"sample"}]}}',
  });
  await client.terraformRegistry.download(
    "namespace",
    "provider_type",
    "version",
    "os",
    "arch"
  );
  assert.deepEqual(requests, [
    "GET /v1/providers/namespace/provider_type/version/download/os/arch",
  ]);
});
