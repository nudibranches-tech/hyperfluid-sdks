# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID
from hyperfluid.models import EnvironmentKind, SecretEnvironment

from hyperfluid.models import SetSecretValueRequest, ConfirmRequest, PinRequest

from perseid_mock import call, decode, mock


class YggdrasilProductsEnvironmentsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}]',
        )
        call(
            client.yggdrasil.products.environments.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments"
            ],
        )

    def test_list_history(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"pin":{"action":"return","at":"2023-12-31T23:59:59.999-05:30","environment":"staging","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}}]',
        )
        call(
            client.yggdrasil.products.environments.list_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/history"
            ],
        )

    def test_update_secret(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.yggdrasil.products.environments.update_secret,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            SecretEnvironment("staging"),
            "resource_id",
            body=decode(SetSecretValueRequest, '{"value":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/secrets/resource_id"
            ],
        )

    def test_data_delete(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}',
        )
        call(
            client.yggdrasil.products.environments.data_delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            EnvironmentKind("staging"),
            body=decode(ConfirmRequest, '{"confirm":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/data/delete"
            ],
        )

    def test_decommission(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}',
        )
        call(
            client.yggdrasil.products.environments.decommission,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            EnvironmentKind("staging"),
            body=decode(ConfirmRequest, '{"confirm":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/decommission"
            ],
        )

    def test_pin(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}',
        )
        call(
            client.yggdrasil.products.environments.pin,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            EnvironmentKind("staging"),
            body=decode(
                PinRequest, '{"release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/pin"
            ],
        )
