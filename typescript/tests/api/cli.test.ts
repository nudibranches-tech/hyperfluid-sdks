// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("cli.retrieve_version", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"version":"sample"}',
  });
  await client.cli.retrieveVersion();
  assert.deepEqual(requests, ["GET /api/v1/cli/version"]);
});

test("cli.download_darwin_aarch64", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  await client.cli.downloadDarwinAarch64();
  assert.deepEqual(requests, ["GET /downloads/hfctl-darwin-aarch64"]);
});

test("cli.download_darwin_aarch64_sha256", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.cli.downloadDarwinAarch64Sha256();
  assert.deepEqual(requests, ["GET /downloads/hfctl-darwin-aarch64.sha256"]);
});

test("cli.download_darwin_x86", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  await client.cli.downloadDarwinX86();
  assert.deepEqual(requests, ["GET /downloads/hfctl-darwin-x86_64"]);
});

test("cli.download_darwin_x86_sha256", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.cli.downloadDarwinX86Sha256();
  assert.deepEqual(requests, ["GET /downloads/hfctl-darwin-x86_64.sha256"]);
});

test("cli.download_aarch64", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  await client.cli.downloadAarch64();
  assert.deepEqual(requests, ["GET /downloads/hfctl-linux-aarch64"]);
});

test("cli.download_aarch64_sha256", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.cli.downloadAarch64Sha256();
  assert.deepEqual(requests, ["GET /downloads/hfctl-linux-aarch64.sha256"]);
});

test("cli.download_x86", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  await client.cli.downloadX86();
  assert.deepEqual(requests, ["GET /downloads/hfctl-linux-x86_64"]);
});

test("cli.download_x86_sha256", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.cli.downloadX86Sha256();
  assert.deepEqual(requests, ["GET /downloads/hfctl-linux-x86_64.sha256"]);
});

test("cli.download_windows_x86", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  await client.cli.downloadWindowsX86();
  assert.deepEqual(requests, ["GET /downloads/hfctl-windows-x86_64.exe"]);
});

test("cli.download_windows_x86_sha256", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.cli.downloadWindowsX86Sha256();
  assert.deepEqual(requests, ["GET /downloads/hfctl-windows-x86_64.exe.sha256"]);
});

test("cli.download_install_ps1", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.cli.downloadInstallPs1();
  assert.deepEqual(requests, ["GET /downloads/install.ps1"]);
});

test("cli.download_install_sh", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.cli.downloadInstallSh();
  assert.deepEqual(requests, ["GET /downloads/install.sh"]);
});
