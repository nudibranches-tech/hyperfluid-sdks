// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, VulnerabilityExportRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("workload_security.vulnerabilities.export_harbor_vulnerabilities", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"ManagedPostgreSQL","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"Other","namespace":"sample","workload":"sample","reason":"image_not_pulled"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}',
  });
  await client.workloadSecurity.vulnerabilities.exportHarborVulnerabilities(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export",
  ]);
});

test("workload_security.vulnerabilities.export_selected_vulnerabilities", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"ManagedPostgreSQL","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"Other","namespace":"sample","workload":"sample","reason":"image_not_pulled"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}',
  });
  await client.workloadSecurity.vulnerabilities.exportSelectedVulnerabilities(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    VulnerabilityExportRequestSerializer.parse(
      parseJson(
        '{"workloads":[{"kind":"AppInstance","name":"sample","namespace":"sample"}]}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export",
  ]);
});

test("workload_security.vulnerabilities.export_org_vulnerabilities", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"ManagedPostgreSQL","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"Other","namespace":"sample","workload":"sample","reason":"image_not_pulled"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}',
  });
  await client.workloadSecurity.vulnerabilities.exportOrgVulnerabilities(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export",
  ]);
});
