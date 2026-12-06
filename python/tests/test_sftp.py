# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateSftpAccountRequest,
    PatchSftpAccountRequest,
    SftpKeyInput,
    PatchSftpSettingsRequest,
)

from perseid_mock import call, decode, mock


class SftpTest(unittest.TestCase):
    def test_list_harbor_sftp_accounts(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.sftp.list_harbor_sftp_accounts,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts"],
        )

    def test_create_harbor_sftp_account(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.sftp.create_harbor_sftp_account,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateSftpAccountRequest,
                '{"access":"read_only","authorized_keys":[{"public_key":"sample"}],"bucket":"sample","login":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts"],
        )

    def test_retrieve_harbor_sftp_account(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.sftp.retrieve_harbor_sftp_account,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_harbor_sftp_account(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.sftp.delete_harbor_sftp_account,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_harbor_sftp_account(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.sftp.update_harbor_sftp_account,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchSftpAccountRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_create_harbor_sftp_account_key(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","fingerprint":"sample","id":"00000000-0000-0000-0000-000000000000","key_type":"sample","public_key":"sample"}',
        )
        call(
            client.sftp.create_harbor_sftp_account_key,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SftpKeyInput, '{"public_key":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys"
            ],
        )

    def test_delete_harbor_sftp_account_key(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.sftp.delete_harbor_sftp_account_key,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_harbor_sftp_buckets(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"bucket":"sample","source_restrictions_enforceable":false,"zone_id":"sample"}]',
        )
        call(
            client.sftp.list_harbor_sftp_buckets,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-buckets"],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"public_exposure_available":false,"zones":[{"conditions":[{"status":"sample","type":"sample"}],"downloads_need_small_reads":false,"enabled":true,"host_key_fingerprints":["sample"],"host_keys_scannable":true,"source_restrictions_enforceable":false,"zone_id":"sample"}]}',
        )
        call(client.sftp.retrieve, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"public_exposure_available":false,"zones":[{"conditions":[{"status":"sample","type":"sample"}],"downloads_need_small_reads":false,"enabled":true,"host_key_fingerprints":["sample"],"host_keys_scannable":true,"source_restrictions_enforceable":false,"zone_id":"sample"}]}',
        )
        call(
            client.sftp.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchSftpSettingsRequest, '{"exposure":"tcp_route"}'),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp"
            ],
        )
