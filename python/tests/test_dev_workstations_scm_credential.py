# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    ReplaceWorkstationScmCredentialRequest,
    RefreshWorkstationScmCredentialRequest,
    VerifyScmTokenRequest,
)

from perseid_mock import call, decode, mock


class DevWorkstationsScmCredentialTest(unittest.TestCase):
    def test_update_dev_workstation_scm_credential(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}',
        )
        call(
            client.dev_workstations_scm_credential.update_dev_workstation_scm_credential,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                ReplaceWorkstationScmCredentialRequest,
                '{"scm_secret_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential"
            ],
        )

    def test_check_health(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_rotate_in_place":false,"checked_at":"2024-03-15T10:30:45.123+02:00","provider":"sample","refresh_observed":true,"remint_observed":false,"restart_observed":false,"source":"minted","state":"expired"}',
        )
        call(
            client.dev_workstations_scm_credential.check_health,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/health"
            ],
        )

    def test_refresh_scm_credential(self) -> None:
        client, requests = mock(
            200, "application/json", '{"requested_at":"2023-12-31T23:59:59.999-05:30"}'
        )
        call(
            client.dev_workstations_scm_credential.refresh_scm_credential,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(RefreshWorkstationScmCredentialRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/refresh"
            ],
        )

    def test_scm_credential_restart_dev_workstation(self) -> None:
        client, requests = mock(
            200, "application/json", '{"requested_at":"2023-12-31T23:59:59.999-05:30"}'
        )
        call(
            client.dev_workstations_scm_credential.scm_credential_restart_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/restart"
            ],
        )

    def test_verify_scm_token(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"login_changed":false,"missing_scopes":["sample"],"state":"valid"}',
        )
        call(
            client.dev_workstations_scm_credential.verify_scm_token,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(VerifyScmTokenRequest, '{"token":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/verify"
            ],
        )
