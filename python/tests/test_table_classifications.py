# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateTableClassificationBody,
    AiClassifyRequestBody,
    UpdateTableClassificationBody,
)

from perseid_mock import call, decode, mock


class TableClassificationsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"classifications":[{"ai_generated":false,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","sensitivity":"restricted","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.table_classifications.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ai_generated":true,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"internal","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.table_classifications.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateTableClassificationBody,
                '{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"restricted","table_fqdn":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications"
            ],
        )

    def test_ai_classify(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"classified_count":-9007199254740993,"failed_count":9007199254740993,"results":[{"compliance_tags":["sample"],"confidence":-2.25,"reasoning":"sample","sensitivity":"internal","table_fqdn":"sample"}]}',
        )
        call(
            client.table_classifications.ai_classify,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AiClassifyRequestBody,
                '{"data_dock_id":"00000000-0000-0000-0000-000000000000","table_fqdns":["sample"]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/ai-classify"
            ],
        )

    def test_list_stats(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ai_classified_count":-9007199254740993,"classified_count":9007199254740993,"confidential_count":-9007199254740993,"financial_count":9007199254740993,"internal_count":-9007199254740993,"legal_count":9007199254740993,"manual_classified_count":-9007199254740993,"pci_count":9007199254740993,"phi_count":-9007199254740993,"pii_count":9007199254740993,"public_count":-9007199254740993,"restricted_count":9007199254740993,"total_tables":-9007199254740993}',
        )
        call(
            client.table_classifications.list_stats,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/stats"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.table_classifications.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ai_generated":true,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"internal","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.table_classifications.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateTableClassificationBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
