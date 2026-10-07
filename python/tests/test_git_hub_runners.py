# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateGithubConnectionRequest,
    UpdateGithubConnectionRequest,
    CreateGithubRunnerRequest,
    UpdateGithubRunnerRequest,
)

from perseid_mock import call, decode, mock


class GitHubRunnersTest(unittest.TestCase):
    def test_list_organization_github_connections(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}]',
        )
        call(
            client.git_hub_runners.list_organization_github_connections,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections"
            ],
        )

    def test_create_organization_github_connection(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}',
        )
        call(
            client.git_hub_runners.create_organization_github_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateGithubConnectionRequest,
                '{"credential":{"kind":"pat","token":"sample"},"name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections"
            ],
        )

    def test_update_organization_github_connection(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}',
        )
        call(
            client.git_hub_runners.update_organization_github_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(
                UpdateGithubConnectionRequest,
                '{"credential":{"kind":"pat","token":"sample"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name"
            ],
        )

    def test_delete_organization_github_connection(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.git_hub_runners.delete_organization_github_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name"
            ],
        )

    def test_list_organization_github_connection_targets(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"can_manage_runners":false,"kind":"user","login":"sample"}]',
        )
        call(
            client.git_hub_runners.list_organization_github_connection_targets,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name/targets"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"connection":"sample","egress_mode":"allowlist","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","max_runners":-123456789,"min_runners":123456789,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":-2147483648,"failed_runners":123456789,"pending_runners":-2147483648,"running_runners":-2147483648}}]',
        )
        call(
            client.git_hub_runners.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connection":"sample","egress_mode":"allowlist","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","max_runners":-123456789,"min_runners":123456789,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":-2147483648,"failed_runners":123456789,"pending_runners":-2147483648,"running_runners":-2147483648}}',
        )
        call(
            client.git_hub_runners.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateGithubRunnerRequest,
                '{"connection":"sample","name":"sample","scope":{"kind":"org","login":"sample"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connection":"sample","egress_mode":"allowlist","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","max_runners":-123456789,"min_runners":123456789,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":-2147483648,"failed_runners":123456789,"pending_runners":-2147483648,"running_runners":-2147483648}}',
        )
        call(
            client.git_hub_runners.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.git_hub_runners.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connection":"sample","egress_mode":"allowlist","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","max_runners":-123456789,"min_runners":123456789,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":-2147483648,"failed_runners":123456789,"pending_runners":-2147483648,"running_runners":-2147483648}}',
        )
        call(
            client.git_hub_runners.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(UpdateGithubRunnerRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"
            ],
        )
