# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class AccessRequestsTest(unittest.TestCase):
    def test_list_organization_service_account_access(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_act_as":[{"display":"sample","user_id":"00000000-0000-0000-0000-000000000000"}],"hidden_lines":123456789,"lines":[{"can_relinquish":true,"can_renew":false,"origin":{"kind":"request","decided_by_platform":true,"request_id":"00000000-0000-0000-0000-000000000000"},"principal":{"display":"sample","id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"},"through":"group"}]}',
        )
        call(
            client.access_requests.list_organization_service_account_access,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/access"
            ],
        )
