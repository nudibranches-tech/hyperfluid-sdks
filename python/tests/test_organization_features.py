# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class OrganizationFeaturesTest(unittest.TestCase):
    def test_list_org_features(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"features":[{"available":false,"enabled":false,"feature":"sapience_resources_enabled","requestable":true}]}',
        )
        call(
            client.organization_features.list_org_features,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests, ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/features"]
        )
