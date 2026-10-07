# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class ModelCatalogTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"models":[{"available":false,"completion_micro_credits_per_mtok":9007199254740993,"description":"sample","display_name":"sample","first_seen_at":"2023-12-31T23:59:59.999-05:30","has_price_tiers":false,"input_modalities":["sample"],"last_seen_at":"2023-12-31T23:59:59.999-05:30","model_id":"sample","output_modalities":["sample"],"pricing":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"prompt_micro_credits_per_mtok":-9007199254740993,"supported_parameters":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","vendor":"sample"}],"total":9007199254740993,"vendors":["sample"]}',
        )
        call(
            client.model_catalog.retrieve, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/model-catalog"
            ],
        )
