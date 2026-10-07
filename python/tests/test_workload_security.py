# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID
from hyperfluid.models import WorkloadKind

from hyperfluid.models import OrgRescanRequestBody, SetOrgSettingsBody

from perseid_mock import call, decode, mock


class WorkloadSecurityTest(unittest.TestCase):
    def test_list_flows(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"available":false,"flows":[{"count":-9007199254740993,"declared":false,"direction":"egress","peer_namespace":"sample","peer_workload":"sample","verdict":"forwarded"}],"window":"sample"}',
        )
        call(
            client.workload_security.list_flows,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/flows"
            ],
        )

    def test_list_map_badges(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"critical":-2147483648,"exposed":true,"fixable":-2147483648,"fixable_high":123456789,"high":-2147483648,"kind":"ManagedPostgreSQL","name":"sample","scan_state":"scanning"}]',
        )
        call(
            client.workload_security.list_map_badges,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/map-badges"
            ],
        )

    def test_list_restarts(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"container":"sample","kind":"Dagster","name":"sample","namespace":"sample","pod":"sample","restart_count":-2147483648}]',
        )
        call(
            client.workload_security.list_restarts,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/restarts"
            ],
        )

    def test_list_workloads(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"containers":-9007199254740993,"counts":{"critical":-123456789,"high":-123456789,"low":-123456789,"medium":123456789,"unknown":2147483647},"egress_policy":false,"exposed":true,"exposure_hosts":["sample"],"fixable":{"critical":-123456789,"high":123456789,"total":2147483647},"images":[{"digest":"sample","image_ref":"sample"}],"ingress_policy":true,"kind":"Trino","name":"sample","namespace":"sample","restart_count":-2147483648,"risk_tier":-123456789,"scan_state":"scanning"}]',
        )
        call(
            client.workload_security.list_workloads,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/workloads"
            ],
        )

    def test_retrieve_workload(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"containers":[{"container":"sample","image_ref":"sample","init_container":true,"pod":"sample","pod_phase":"sample","ready":false,"restart_count":-2147483648}],"images":[{"counts":{"critical":2147483647,"high":-123456789,"low":-123456789,"medium":-123456789,"unknown":2147483647},"digest":"sample","findings_truncated":true,"fixable":{"critical":-2147483648,"high":2147483647,"total":2147483647},"image_ref":"sample","running_in":[{"kind":"AppInstance","name":"sample","namespace":"sample"}],"scan_state":"scanning","status":"failed","trigger":"scheduled"}],"network":{"egress_policy":true,"exposed":false,"exposure_hosts":["sample"],"ingress_policy":false,"links_in":[{"name":"sample","peer_kind":"GithubRunner","peer_name":"sample","ports":[{"port":-123456789,"protocol":"sample"}],"ready":false}],"links_out":[{"name":"sample","peer_kind":"Other","peer_name":"sample","ports":[{"port":2147483647,"protocol":"sample"}],"ready":true}]},"observed":{"available":false,"flows":[{"count":-9007199254740993,"declared":true,"direction":"egress","peer_namespace":"sample","peer_workload":"sample","verdict":"dropped"}],"window":"sample"},"workload":{"containers":9007199254740993,"counts":{"critical":-123456789,"high":-2147483648,"low":-123456789,"medium":2147483647,"unknown":-123456789},"egress_policy":false,"exposed":true,"exposure_hosts":["sample"],"fixable":{"critical":123456789,"high":-2147483648,"total":-123456789},"images":[{"digest":"sample","image_ref":"sample"}],"ingress_policy":true,"kind":"Agent","name":"sample","namespace":"sample","restart_count":2147483647,"risk_tier":2147483647,"scan_state":"queued"}}',
        )
        call(
            client.workload_security.retrieve_workload,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "namespace",
            WorkloadKind("ContainerApp"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/workloads/namespace/ContainerApp/name"
            ],
        )

    def test_retrieve_image(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"digest":"sample","findings_truncated":false,"fixable":{"critical":-123456789,"high":123456789,"total":2147483647},"image_ref":"sample","running_in":[{"kind":"ComputeDock","name":"sample","namespace":"sample"}],"scan_state":"failed","status":"failed","trigger":"manual"}',
        )
        call(
            client.workload_security.retrieve_image,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "digest",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/images/digest"
            ],
        )

    def test_retrieve_overview(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"harbors":[{"critical":-9007199254740993,"exposed_with_critical":-9007199254740993,"fixable":9007199254740993,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","high":9007199254740993,"images":9007199254740993,"no_policy":-9007199254740993,"stale_scans":-9007199254740993,"workloads":-9007199254740993}],"pipeline":{"broken":false,"degraded":false,"disabled":false,"failed":9007199254740993,"inflight":9007199254740993,"reasons":["sample"]},"posture":{"best_risk_tier":123456789,"critical":-9007199254740993,"exposed_with_critical":9007199254740993,"fixable":-9007199254740993,"high":9007199254740993,"images":-9007199254740993,"no_policy":9007199254740993,"stale_scans":-9007199254740993,"workloads":-9007199254740993},"scanned_within_schedule_pct":-0.000123456789,"stale":[{"counts":{"critical":2147483647,"high":123456789,"low":123456789,"medium":-123456789,"unknown":123456789},"digest":"sample","fixable":{"critical":2147483647,"high":-2147483648,"total":2147483647},"image_ref":"sample","organizations":[{"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"scan_state":"stale","workloads":9007199254740993}],"workloads":[{"containers":-9007199254740993,"counts":{"critical":2147483647,"high":-123456789,"low":-123456789,"medium":2147483647,"unknown":123456789},"egress_policy":true,"exposed":true,"exposure_hosts":["sample"],"fixable":{"critical":2147483647,"high":-123456789,"total":-2147483648},"images":[{"digest":"sample","image_ref":"sample"}],"ingress_policy":true,"kind":"Pipeline","name":"sample","namespace":"sample","restart_count":123456789,"risk_tier":-2147483648,"scan_state":"never_scanned"}]}',
        )
        call(
            client.workload_security.retrieve_overview,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/overview"
            ],
        )

    def test_rescan(self) -> None:
        client, requests = mock(200, "application/json", '{"queued":-9007199254740993}')
        call(
            client.workload_security.rescan,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(OrgRescanRequestBody, '{"scope":"digest"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/rescan"
            ],
        )

    def test_list_settings(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_hours":-2147483648,"platform_effective_hours":-2147483648}',
        )
        call(
            client.workload_security.list_settings,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/settings"
            ],
        )

    def test_update_settings(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_hours":-2147483648,"platform_effective_hours":-2147483648}',
        )
        call(
            client.workload_security.update_settings,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetOrgSettingsBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/settings"
            ],
        )
