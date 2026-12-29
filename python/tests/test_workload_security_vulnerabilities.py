# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import VulnerabilityExportRequest

from perseid_mock import call, decode, mock


class WorkloadSecurityVulnerabilitiesTest(unittest.TestCase):
    def test_export_harbor_vulnerabilities(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"Trino","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"ComputeDock","namespace":"sample","workload":"sample","reason":"scan_pending"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}',
        )
        call(
            client.workload_security.vulnerabilities.export_harbor_vulnerabilities,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"
            ],
        )

    def test_export_selected_vulnerabilities(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"Trino","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"ComputeDock","namespace":"sample","workload":"sample","reason":"scan_pending"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}',
        )
        call(
            client.workload_security.vulnerabilities.export_selected_vulnerabilities,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                VulnerabilityExportRequest,
                '{"workloads":[{"kind":"AppInstance","name":"sample","namespace":"sample"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"
            ],
        )

    def test_export_org_vulnerabilities(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"Trino","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"ComputeDock","namespace":"sample","workload":"sample","reason":"scan_pending"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}',
        )
        call(
            client.workload_security.vulnerabilities.export_org_vulnerabilities,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"
            ],
        )
