# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from hyperfluid.models import CreateConnectorIngestRequest

from perseid_mock import call, decode, mock


class OpenDataTest(unittest.TestCase):
    def test_retrieve_catalog(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"datasets":[{"columns":[{"description":"sample","name":"sample","trino_type":"sample"}],"csv_delimiter":"sample","description":"sample","estimated_size_mb":2147483647,"id":"sample","license":"sample","name":"sample","provider":"sample","update_frequency":"sample","url":"sample"}]}',
        )
        call(client.open_data.retrieve_catalog)
        self.assertEqual(requests, ["GET /api/v1/open-data/catalog"])

    def test_list_connectors(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connectors":[{"category":"sample","description":"sample","params_schema":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"region":"sample","slug":"sample","title":"sample"}]}',
        )
        call(client.open_data.list_connectors)
        self.assertEqual(requests, ["GET /api/v1/opendata/connectors"])

    def test_create_ingestion(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":false,"type":"sample"}',
        )
        call(
            client.open_data.create_ingestion,
            body=decode(
                CreateConnectorIngestRequest,
                '{"connector_slug":"sample","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","params":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"pipeline":{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","organization_slug":"sample"},"schema_name":"sample","table_name":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/opendata/ingestions"])
