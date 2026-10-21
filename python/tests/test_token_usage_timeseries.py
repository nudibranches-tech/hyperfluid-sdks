# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class TokenUsageTimeseriesTest(unittest.TestCase):
    def test_list_by_model(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"input_tokens":-9007199254740993,"model":"sample","output_tokens":-9007199254740993,"ts":9007199254740993}]',
        )
        call(
            client.token_usage.timeseries.list_by_model,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-model"
            ],
        )

    def test_list_by_principal(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"input_tokens":-9007199254740993,"output_tokens":9007199254740993,"principal_id":"sample","principal_type":"sample","ts":-9007199254740993}]',
        )
        call(
            client.token_usage.timeseries.list_by_principal,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-principal"
            ],
        )
