# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetOrgSettingsBody

from perseid_mock import call, decode, mock


class WorkloadSecuritySettingsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_hours":-2147483648,"platform_effective_hours":-2147483648}',
        )
        call(
            client.workload_security.settings.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/settings"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_hours":-2147483648,"platform_effective_hours":-2147483648}',
        )
        call(
            client.workload_security.settings.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetOrgSettingsBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/settings"
            ],
        )
