# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateModelServingRequest, PatchModelServingRequest

from perseid_mock import call, decode, mock


class ModelServingTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}]',
        )
        call(client.model_serving.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}',
        )
        call(
            client.model_serving.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateModelServingRequest,
                '{"display_name":"sample","model_id":"sample","model_type":"generation","runtime":"encoder"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings"
            ],
        )

    def test_retrieve_gpu_availability(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budget":-9007199254740993,"budget_remaining":9007199254740993,"entitled":false,"fleet_allocatable":123456789,"fleet_free":-2147483648,"fleet_schedulable_allocatable":2147483647,"held":-9007199254740993,"max_grantable":123456789}',
        )
        call(
            client.model_serving.retrieve_gpu_availability,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/gpu-availability"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}',
        )
        call(
            client.model_serving.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.model_serving.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}',
        )
        call(
            client.model_serving.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(PatchModelServingRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"
            ],
        )
