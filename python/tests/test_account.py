# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from hyperfluid.models import UpdateAccountProfile

from perseid_mock import call, decode, mock


class AccountTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"identity_providers":[{"alias":"sample","display_name":"sample","enforced_by_platform":true,"linked":true,"suspended_by_platform":false}],"mfa_required":true,"otp_authenticators":[{"id":"sample"}],"username":"sample"}',
        )
        call(client.account.retrieve)
        self.assertEqual(requests, ["GET /api/v1/users/me/account"])

    def test_list_users_connected_apps(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"id":"hfctl","sessions":[{"current":true,"id":"sample","last_access_at":"2023-12-31T23:59:59.999-05:30","started_at":"2023-12-31T23:59:59.999-05:30"}]}]',
        )
        call(client.account.list_users_connected_apps)
        self.assertEqual(requests, ["GET /api/v1/users/me/connected-apps"])

    def test_disconnect_my_app(self) -> None:
        client, requests = mock(204, None, "")
        call(client.account.disconnect_my_app, "app_id")
        self.assertEqual(requests, ["DELETE /api/v1/users/me/connected-apps/app_id"])

    def test_delete_user_connected_app_session(self) -> None:
        client, requests = mock(204, None, "")
        call(client.account.delete_user_connected_app_session, "app_id", "session_id")
        self.assertEqual(
            requests,
            ["DELETE /api/v1/users/me/connected-apps/app_id/sessions/session_id"],
        )

    def test_unlink_my_identity_provider(self) -> None:
        client, requests = mock(204, None, "")
        call(client.account.unlink_my_identity_provider, "alias")
        self.assertEqual(requests, ["DELETE /api/v1/users/me/identity-providers/alias"])

    def test_update_users_profile(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.account.update_users_profile,
            body=decode(
                UpdateAccountProfile, '{"first_name":"sample","last_name":"sample"}'
            ),
        )
        self.assertEqual(requests, ["PUT /api/v1/users/me/profile"])

    def test_list_users_sessions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"clients":["sample"],"current":true,"id":"sample","last_access_at":"2023-12-31T23:59:59.999-05:30","started_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(client.account.list_users_sessions)
        self.assertEqual(requests, ["GET /api/v1/users/me/sessions"])

    def test_revoke_my_other_sessions(self) -> None:
        client, requests = mock(
            200, "application/json", '{"revoked":-9007199254740993}'
        )
        call(client.account.revoke_my_other_sessions)
        self.assertEqual(requests, ["DELETE /api/v1/users/me/sessions"])

    def test_revoke_my_session(self) -> None:
        client, requests = mock(204, None, "")
        call(client.account.revoke_my_session, "session_id")
        self.assertEqual(requests, ["DELETE /api/v1/users/me/sessions/session_id"])
