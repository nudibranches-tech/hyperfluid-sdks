# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class TrinoConnectorsTest(unittest.TestCase):
    def test_list_organization_trino_connectors(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"connector_kind":"sample","docs_url":"sample","family":"sample","params_schema":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"supports_managed_credentials":true}]',
        )
        call(
            client.trino_connectors.list_organization_trino_connectors,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/trino/connectors"
            ],
        )
