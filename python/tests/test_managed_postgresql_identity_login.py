# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import EnrollIdentityLoginRequest, IssueTemporaryPasswordRequest

from perseid_mock import call, decode, mock


class ManagedPostgresqlIdentityLoginTest(unittest.TestCase):
    def test_retrieve_organization_managed_postgresql_identity_login(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}',
        )
        call(
            client.managed_postgresql_identity_login.retrieve_organization_managed_postgresql_identity_login,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login"
            ],
        )

    def test_update_organization_managed_postgresql_identity_login_enrollment(
        self,
    ) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}',
        )
        call(
            client.managed_postgresql_identity_login.update_organization_managed_postgresql_identity_login_enrollment,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(EnrollIdentityLoginRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment"
            ],
        )

    def test_delete_organization_managed_postgresql_identity_login_enrollment(
        self,
    ) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgresql_identity_login.delete_organization_managed_postgresql_identity_login_enrollment,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment"
            ],
        )

    def test_update_organization_managed_postgresql_identity_login_password(
        self,
    ) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}',
        )
        call(
            client.managed_postgresql_identity_login.update_organization_managed_postgresql_identity_login_password,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                IssueTemporaryPasswordRequest,
                '{"password_id":"00000000-0000-0000-0000-000000000000","scram_verifier":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password"
            ],
        )

    def test_revoke_managed_postgresql_temporary_password(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgresql_identity_login.revoke_managed_postgresql_temporary_password,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password"
            ],
        )
