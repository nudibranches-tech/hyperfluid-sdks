# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateOrganizationRequestBody,
    SetOrganizationLogsRetentionRequestBody,
)

from perseid_mock import call, decode, mock


class OrganizationsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}]',
        )
        call(client.organizations.list)
        self.assertEqual(requests, ["GET /api/v1/organizations"])

    def test_create_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.organizations.create_crd,
            body=decode(
                CreateOrganizationRequestBody, '{"name":"sample","slug":"sample"}'
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/organizations/crd"])

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}',
        )
        call(
            client.organizations.retrieve, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests, ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.organizations.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"],
        )

    def test_update_logs_retention(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}',
        )
        call(
            client.organizations.update_logs_retention,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetOrganizationLogsRetentionRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs-retention"
            ],
        )

    def test_retrieve_overview(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ai_agents":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"app_instances":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false},"catalogs":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"container_apps":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"dashboards":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"databases":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"dev_workstations":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"key_value_caches":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"message_queues":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"model_servings":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false},"nextflow":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"pipelines":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"rabbitmqs":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"registry_projects":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"sql_clusters":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false}}',
        )
        call(
            client.organizations.retrieve_overview,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview"],
        )
