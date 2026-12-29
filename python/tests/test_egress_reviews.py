# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    AcceptEgressItemRequest,
    EscalateEgressItemRequest,
    RefuseEgressItemRequest,
)

from perseid_mock import call, decode, mock


class EgressReviewsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"harbor_id":"sample","harbor_slug":"sample","item":{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"},"list_name":"sample"}]',
        )
        call(client.egress.reviews.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews"
            ],
        )

    def test_accept(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}',
        )
        call(
            client.egress.reviews.accept,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            "item_key",
            body=decode(AcceptEgressItemRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/accept"
            ],
        )

    def test_escalate(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}',
        )
        call(
            client.egress.reviews.escalate,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            "item_key",
            body=decode(EscalateEgressItemRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/escalate"
            ],
        )

    def test_refuse(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}',
        )
        call(
            client.egress.reviews.refuse,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            "item_key",
            body=decode(RefuseEgressItemRequest, '{"comment":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/refuse"
            ],
        )
