# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetKeyBudgetBody

from perseid_mock import call, decode, mock


class LlmCreditsTest(unittest.TestCase):
    def test_list_organization_sapience_credits(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"balance_micro_credits":-9007199254740993,"lifetime_granted_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.llm_credits.list_organization_sapience_credits,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits"
            ],
        )

    def test_list_organization_sapience_credits_budgets(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budgets":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2024-03-15T10:30:45.123+02:00","window":"daily"}]}',
        )
        call(
            client.llm_credits.list_organization_sapience_credits_budgets,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"
            ],
        )

    def test_update_organization_sapience_credits_budgets(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2023-12-31T23:59:59.999-05:30","window":"rolling4h"}',
        )
        call(
            client.llm_credits.update_organization_sapience_credits_budgets,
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

    def test_delete_organization_sapience_credit_budget(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.llm_credits.delete_organization_sapience_credit_budget,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_organization_sapience_credits_by_model(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"models":[{"calls":-9007199254740993,"model_id":"sample","spent_micro_credits":9007199254740993}]}',
        )
        call(
            client.llm_credits.retrieve_organization_sapience_credits_by_model,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/by-model"
            ],
        )

    def test_retrieve_organization_sapience_credits_ledger(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"lines":[{"amount_micro_credits":-9007199254740993,"balance_after_micro_credits":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample"}],"total":9007199254740993}',
        )
        call(
            client.llm_credits.retrieve_organization_sapience_credits_ledger,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/ledger"
            ],
        )
