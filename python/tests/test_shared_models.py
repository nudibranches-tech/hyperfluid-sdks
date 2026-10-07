# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class SharedModelsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"cpu":"sample","gpu":-2147483648,"kind":"sample","memory":"sample","model_type":"sample","name":"sample","phase":"sample","runtime":"sample"}]',
        )
        call(client.shared_models.list)
        self.assertEqual(requests, ["GET /api/v1/shared-models"])

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"cpu":"sample","gpu":-2147483648,"kind":"sample","memory":"sample","model_type":"sample","name":"sample","phase":"sample","runtime":"sample"}',
        )
        call(client.shared_models.retrieve, "name")
        self.assertEqual(requests, ["GET /api/v1/shared-models/name"])
