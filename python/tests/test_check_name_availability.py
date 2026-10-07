# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class CheckNameAvailabilityTest(unittest.TestCase):
    def test_check_harbor_name_available(self) -> None:
        client, requests = mock(200, "application/json", '{"available":false}')
        call(
            client.check_name_availability.check_harbor_name_available,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/name/available"
            ],
        )
