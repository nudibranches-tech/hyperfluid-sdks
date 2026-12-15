# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateUserPoolRequest, UserPoolSpec

from perseid_mock import call, decode, mock


class UserPoolsTest(unittest.TestCase):
    def test_retrieve_organization_harbor_user_pool_policy(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"enabled":false,"open_sign_up":true,"organization_connections":false,"social_connections":true,"without_mfa":false}',
        )
        call(
            client.user_pools.retrieve_organization_harbor_user_pool_policy,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pool-policy"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"name":"sample","spec":{"displayName":"sample"}}]',
        )
        call(
            client.user_pools.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200, "application/json", '{"name":"sample","spec":{"displayName":"sample"}}'
        )
        call(
            client.user_pools.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateUserPoolRequest,
                '{"name":"sample","spec":{"displayName":"sample"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200, "application/json", '{"name":"sample","spec":{"displayName":"sample"}}'
        )
        call(
            client.user_pools.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200, "application/json", '{"name":"sample","spec":{"displayName":"sample"}}'
        )
        call(
            client.user_pools.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            body=decode(UserPoolSpec, '{"displayName":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.user_pools.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name"
            ],
        )

    def test_list_activity(self) -> None:
        client, requests = mock(
            200, "application/json", '[{"kind":"sample","time":9007199254740993}]'
        )
        call(
            client.user_pools.list_activity,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/activity"
            ],
        )

    def test_retrieve_summary(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"failed_sign_ins_24h":-9007199254740993,"monthly_active_users":9007199254740993,"passkey_sign_ins_24h":-9007199254740993,"sign_ins_24h":9007199254740993,"users":-9007199254740993}',
        )
        call(
            client.user_pools.retrieve_summary,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/summary"
            ],
        )
