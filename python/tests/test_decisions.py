# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import DecisionRequest

from perseid_mock import call, decode, mock


class DecisionsTest(unittest.TestCase):
    def test_decide_model_serving(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"answers":[{"index":-2147483648,"options":[{"label":"sample","probability":12345.6789012345}],"type":"score"}],"id":"sample","model":"sample","object":"sample","usage":{"decisions":2147483647,"prompt_tokens":-9007199254740993}}',
        )
        call(
            client.decisions.decide_model_serving,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(
                DecisionRequest,
                '{"questions":[{"question":"sample","type":"noul"}],"state":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name/decisions"
            ],
        )

    def test_decide_shared_model(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"answers":[{"index":-2147483648,"options":[{"label":"sample","probability":12345.6789012345}],"type":"score"}],"id":"sample","model":"sample","object":"sample","usage":{"decisions":2147483647,"prompt_tokens":-9007199254740993}}',
        )
        call(
            client.decisions.decide_shared_model,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(
                DecisionRequest,
                '{"questions":[{"question":"sample","type":"noul"}],"state":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions"
            ],
        )
