# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    OrganizationCreate,
    CustomerOrganizationUpdate,
    OrganizationConnectionSpec,
)

from perseid_mock import call, decode, mock


class UserPoolsOrganizationsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":false}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":true,"sso_required":true},"slug":"sample"}],"total":9007199254740993}',
        )
        call(
            client.user_pools.organizations.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
        )
        call(
            client.user_pools.organizations.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            body=decode(OrganizationCreate, '{"name":"sample","slug":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
        )
        call(
            client.user_pools.organizations.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.user_pools.organizations.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
        )
        call(
            client.user_pools.organizations.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            body=decode(CustomerOrganizationUpdate, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"
            ],
        )

    def test_update_connection(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
        )
        call(
            client.user_pools.organizations.update_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            body=decode(
                OrganizationConnectionSpec,
                '{"client_id":"sample","client_secret":"sample","display_name":"sample","preset":"Microsoft"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection"
            ],
        )

    def test_delete_connection(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
        )
        call(
            client.user_pools.organizations.delete_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection"
            ],
        )

    def test_verify_domain(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}',
        )
        call(
            client.user_pools.organizations.verify_domain,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            "domain",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/domains/domain/verify"
            ],
        )
