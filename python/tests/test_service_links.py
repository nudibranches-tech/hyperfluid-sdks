# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateServiceLinkRequestBody

from perseid_mock import call, decode, mock


class ServiceLinksTest(unittest.TestCase):
    def test_retrieve_organization_harbor_environment_map(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"links":[{"consumer":{"kind":"Trino","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":123456789,"protocol":"sample"}],"ready":false,"target":{"kind":"HfKeyValueCache","name":"sample"},"target_port_names":["sample"]}],"services":[{"exposed":false,"kind":"Pipeline","name":"sample"}]}',
        )
        call(
            client.service_links.retrieve_organization_harbor_environment_map,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/environment-map"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"consumer":{"kind":"DevWorkstation","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":-2147483648,"protocol":"sample"}],"ready":false,"target":{"kind":"HfRabbitMq","name":"sample"},"target_port_names":["sample"]}]',
        )
        call(
            client.service_links.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"consumer":{"kind":"DevWorkstation","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":-2147483648,"protocol":"sample"}],"ready":false,"target":{"kind":"HfRabbitMq","name":"sample"},"target_port_names":["sample"]}',
        )
        call(
            client.service_links.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateServiceLinkRequestBody,
                '{"consumer":{"kind":"DevWorkstation","name":"sample"},"target":{"kind":"HfRabbitMq","name":"sample"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_links.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links/name"
            ],
        )
