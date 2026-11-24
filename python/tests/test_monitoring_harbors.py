# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class MonitoringHarborsTest(unittest.TestCase):
    def test_retrieve_container_apps_usage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"apps":[{"app_id":"00000000-0000-0000-0000-000000000000","cpu_allocation_millicores":-2147483648,"cpu_millicores":[{"ts":-9007199254740993}],"instances":[{"name":"sample","restarts":-9007199254740993}],"memory_limit_mib":-2147483648,"memory_mib":[{"ts":9007199254740993}],"restarts":9007199254740993}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","range":"sample"}',
        )
        call(
            client.monitoring.harbors.retrieve_container_apps_usage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/usage"
            ],
        )

    def test_retrieve_virtual_machines_usage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"harbor_id":"00000000-0000-0000-0000-000000000000","range":"sample","virtual_machines":[{"cpu_millicores":[{"ts":9007199254740993}],"memory_mib":[{"ts":-9007199254740993}],"name":"sample"}]}',
        )
        call(
            client.monitoring.harbors.retrieve_virtual_machines_usage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/usage"
            ],
        )

    def test_retrieve_volumes_usage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"harbor_id":"00000000-0000-0000-0000-000000000000","volumes":[{"name":"sample"}]}',
        )
        call(
            client.monitoring.harbors.retrieve_volumes_usage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/usage"
            ],
        )
