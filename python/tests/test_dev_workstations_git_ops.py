# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CheckoutRequest, CommitRequest, DiscardRequest, PrRequest

from perseid_mock import call, decode, mock


class DevWorkstationsGitOpsTest(unittest.TestCase):
    def test_list_dev_workstation_agent_git_branches(self) -> None:
        client, requests = mock(
            200, "application/json", '{"branches":["sample"],"current":"sample"}'
        )
        call(
            client.dev_workstations_git_ops.list_dev_workstation_agent_git_branches,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/branches"
            ],
        )

    def test_agent_git_checkout_dev_workstation(self) -> None:
        client, requests = mock(
            200, "application/json", '{"branches":["sample"],"current":"sample"}'
        )
        call(
            client.dev_workstations_git_ops.agent_git_checkout_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CheckoutRequest, '{"branch":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/checkout"
            ],
        )

    def test_agent_git_commit_dev_workstation(self) -> None:
        client, requests = mock(200, "application/json", '{"sha":"sample"}')
        call(
            client.dev_workstations_git_ops.agent_git_commit_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CommitRequest, '{"message":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/commit"
            ],
        )

    def test_retrieve_dev_workstation_agent_git_diff(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"clean":false,"diff":"sample","files":[{"path":"sample","status":"sample"}]}',
        )
        call(
            client.dev_workstations_git_ops.retrieve_dev_workstation_agent_git_diff,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/diff"
            ],
        )

    def test_agent_git_discard_dev_workstation(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_git_ops.agent_git_discard_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DiscardRequest, '{"path":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/discard"
            ],
        )

    def test_agent_git_dev_workstation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branch":"sample","state":"sample","url":"sample"}',
        )
        call(
            client.dev_workstations_git_ops.agent_git_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PrRequest, '{"title":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/pr"
            ],
        )

    def test_list_dev_workstation_agent_git_prs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"checks":"failure","from_workstation":true,"head_ref":"sample","number":9007199254740993,"state":"sample","title":"sample","url":"sample"}]',
        )
        call(
            client.dev_workstations_git_ops.list_dev_workstation_agent_git_prs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/prs"
            ],
        )

    def test_list_dev_workstation_agent_git_repos(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"branch":"sample","cloned":true,"dir":"sample","dirty":true,"is_primary":true,"url":"sample"}]',
        )
        call(
            client.dev_workstations_git_ops.list_dev_workstation_agent_git_repos,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/repos"
            ],
        )
