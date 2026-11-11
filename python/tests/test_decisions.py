# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SystemOneRequest

from perseid_mock import call, decode, mock


class DecisionsTest(unittest.TestCase):
    def test_decide_model_serving(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"answers":{"alpha":{"type":"choice","choice":"sample","confidence":0.1,"probabilities":{"alpha":0.1}}},"model":"sample","usage":{"input_tokens":-9007199254740993,"output_tokens":-9007199254740993}}',
        )
        call(
            client.decisions.decide_model_serving,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(
                SystemOneRequest,
                '{"questions":{"alpha":{"type":"choice"}},"state":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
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
            '{"answers":{"alpha":{"type":"choice","choice":"sample","confidence":0.1,"probabilities":{"alpha":0.1}}},"model":"sample","usage":{"input_tokens":-9007199254740993,"output_tokens":-9007199254740993}}',
        )
        call(
            client.decisions.decide_shared_model,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(
                SystemOneRequest,
                '{"questions":{"alpha":{"type":"choice"}},"state":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions"
            ],
        )
