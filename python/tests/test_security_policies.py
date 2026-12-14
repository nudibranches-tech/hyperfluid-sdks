# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class SecurityPoliciesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"policies":[{"policy":"dev_workstations_service_link_consumer","value":{"type":"bool","value":true}}]}',
        )
        call(
            client.security_policies.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies"],
        )
