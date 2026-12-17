# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class LlmTokenBudgetsBudgetsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"default_class":"sample","enforce_monthly":true,"models":[{"class_applies":true,"model":"sample","owner":"shared","service_class":"sample","source":"default"}],"month_end":"2024-03-15T10:30:45.123+02:00","month_start":"2023-12-31T23:59:59.999-05:30","off_peak":{"active_now":false,"discount_percent":2147483647,"enabled":true},"offpeak_eligible":false,"scopes":[{"budget_window":"slot","scope":"sample","used_consumed":-9007199254740993,"used_counted":9007199254740993}],"slot_end":"2023-12-31T23:59:59.999-05:30","slot_start":"2024-03-15T10:30:45.123+02:00","time_zone":"sample"}',
        )
        call(
            client.llm_token_budgets.budgets.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets"
            ],
        )
