# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateCodeSessionRequest,
    UpdateCodeSessionRequest,
    ForkCodeSessionRequest,
    CodePullRequestRequest,
)

from perseid_mock import call, decode, mock


class CodeSessionsTest(unittest.TestCase):
    def test_code_list_organization_sessions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view"}]',
        )
        call(
            client.code.sessions.code_list_organization_sessions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"
            ],
        )

    def test_code_list_sessions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view"}]',
        )
        call(
            client.code.sessions.code_list_sessions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
        )
        call(
            client.code.sessions.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateCodeSessionRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
        )
        call(
            client.code.sessions.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.code.sessions.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
        )
        call(
            client.code.sessions.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateCodeSessionRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_abort(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.code.sessions.abort,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/abort"
            ],
        )

    def test_list_agents(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"description":"sample","mode":"sample","name":"sample"}]',
        )
        call(
            client.code.sessions.list_agents,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/agents"
            ],
        )

    def test_list_changes(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"diff":"sample","files":[{"additions":-9007199254740993,"deletions":-9007199254740993,"path":"sample","status":"sample"}]}',
        )
        call(
            client.code.sessions.list_changes,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes"
            ],
        )

    def test_list_commands(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"kind":"command","name":"sample","source":"sample"}]',
        )
        call(
            client.code.sessions.list_commands,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/commands"
            ],
        )

    def test_compact(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.code.sessions.compact,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/compact"
            ],
        )

    def test_retrieve_context(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"cache_read":-9007199254740993,"cache_write":9007199254740993,"input":9007199254740993,"output":-9007199254740993,"reasoning":9007199254740993,"used_tokens":-9007199254740993}',
        )
        call(
            client.code.sessions.retrieve_context,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/context"
            ],
        )

    def test_fork(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
        )
        call(
            client.code.sessions.fork,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ForkCodeSessionRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/fork"
            ],
        )

    def test_retrieve_network(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"always_allowed":["platform_api"],"blocked":[{"count":-9007199254740993,"destination":"sample","last_seen":"2023-12-31T23:59:59.999-05:30"}],"blocked_available":false,"lists":["sample"],"window_secs":9007199254740993}',
        )
        call(
            client.code.sessions.retrieve_network,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/network"
            ],
        )

    def test_list_ports(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ports":[{"declared":false,"detected":false,"port":2147483647}],"skipped":[{"port":-123456789,"reason":"sample"}]}',
        )
        call(
            client.code.sessions.list_ports,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports"
            ],
        )

    def test_update_preview_authorize(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.code.sessions.update_preview_authorize,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            1,
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1"
            ],
        )

    def test_pull_request(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branch":"sample","repository":"sample","url":"sample"}',
        )
        call(
            client.code.sessions.pull_request,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CodePullRequestRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/pull-request"
            ],
        )

    def test_list_resources(self) -> None:
        client, requests = mock(
            200, "application/json", '{"measured_at":"2023-12-31T23:59:59.999-05:30"}'
        )
        call(
            client.code.sessions.list_resources,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources"
            ],
        )

    def test_retry(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
        )
        call(
            client.code.sessions.retry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"
            ],
        )

    def test_retrieve_shell_output(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"cursor":-9007199254740993,"output":"sample","skipped":false}',
        )
        call(
            client.code.sessions.retrieve_shell_output,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "command_id",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/shell/command_id/output"
            ],
        )
