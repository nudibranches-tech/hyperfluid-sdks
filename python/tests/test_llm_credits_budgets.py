# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetKeyBudgetBody

from perseid_mock import call, decode, mock


class LlmCreditsBudgetsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budgets":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2024-03-15T10:30:45.123+02:00","window":"daily"}]}',
        )
        call(
            client.llm_credits.budgets.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2023-12-31T23:59:59.999-05:30","window":"rolling4h"}',
        )
        call(
            client.llm_credits.budgets.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetKeyBudgetBody,
                '{"api_key_id":"00000000-0000-0000-0000-000000000000","credits":9007199254740993,"window":"monthly"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.llm_credits.budgets.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
