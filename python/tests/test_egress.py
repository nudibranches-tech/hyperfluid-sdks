# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    SetOrganizationEgressRequest,
    AcceptEgressOfferRequest,
    SetHarborEgressRequest,
)

from perseid_mock import call, decode, mock


class EgressTest(unittest.TestCase):
    def test_get_organization_egress(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}',
        )
        call(
            client.egress.get_organization_egress,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"],
        )

    def test_set_organization_egress(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}',
        )
        call(
            client.egress.set_organization_egress,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetOrganizationEgressRequest, '{"follows_platform":true}'),
        )
        self.assertEqual(
            requests,
            ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"],
        )

    def test_retrieve_explain(self) -> None:
        client, requests = mock(
            200, "application/json", '{"destination":"sample","verdict":"allowed"}'
        )
        call(
            client.egress.retrieve_explain, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/explain"
            ],
        )

    def test_retrieve_mode(self) -> None:
        client, requests = mock(200, "application/json", '{"tenant_mode":"Audit"}')
        call(client.egress.retrieve_mode, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/mode"
            ],
        )

    def test_accept_offer(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}',
        )
        call(
            client.egress.accept_offer,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "platform_rule",
            body=decode(AcceptEgressOfferRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/offers/platform_rule/accept"
            ],
        )

    def test_get_harbor_egress(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"follows_organization":false,"items":[{"applied":false,"destination":"sample","rule":{},"source":"organization_entry"}],"list_missing":false,"lists":[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"expired"}],"name":"sample","resource_version":"sample"}],"not_covered":[{"rule":{}}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]}}',
        )
        call(
            client.egress.get_harbor_egress,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"
            ],
        )

    def test_set_harbor_egress(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"follows_organization":false,"items":[{"applied":false,"destination":"sample","rule":{},"source":"organization_entry"}],"list_missing":false,"lists":[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"expired"}],"name":"sample","resource_version":"sample"}],"not_covered":[{"rule":{}}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]}}',
        )
        call(
            client.egress.set_harbor_egress,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetHarborEgressRequest, '{"follows_organization":true}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"
            ],
        )

    def test_list_dropped(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"count":-9007199254740993,"destination":"sample","kind":"sample","last_seen":"sample"}]',
        )
        call(
            client.egress.list_dropped,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/dropped"
            ],
        )

    def test_list_managers(self) -> None:
        client, requests = mock(
            200, "application/json", '[{"display_name":"sample","kind":"sample"}]'
        )
        call(
            client.egress.list_managers,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/managers"
            ],
        )
