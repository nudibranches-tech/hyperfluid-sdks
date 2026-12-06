# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetSelfLimitsRequest

from perseid_mock import call, decode, mock


class LlmTokenBudgetsBudgetsLimitsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"limits":[{"budget_window":"month","limit_tokens":-9007199254740993,"scope":"sample"}]}',
        )
        call(
            client.llm_token_budgets.budgets.limits.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"limits":[{"budget_window":"month","limit_tokens":-9007199254740993,"scope":"sample"}]}',
        )
        call(
            client.llm_token_budgets.budgets.limits.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetSelfLimitsRequest,
                '{"limits":[{"budget_window":"month","limit_tokens":9007199254740993,"scope":"sample"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits"
            ],
        )
