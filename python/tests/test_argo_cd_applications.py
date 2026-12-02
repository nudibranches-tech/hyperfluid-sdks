# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    ArgocdPauseRequest,
    ArgocdRefreshRequest,
    ArgocdResumeRequest,
    ArgocdSyncRequest,
)

from perseid_mock import call, decode, mock


class ArgoCdApplicationsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connection":{"host":"sample","project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"ui_base_url":"sample"},"counters":{"failing":-123456789,"out_of_sync":-123456789,"paused":-123456789,"synced":123456789,"total":2147483647},"items":[{"auto_sync":{"prune":false,"self_heal":true,"state":"manual"},"container_apps":[{"name":"sample"}],"health":"progressing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample"}]}',
        )
        call(
            client.argo_cd.applications.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}',
        )
        call(
            client.argo_cd.applications.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.argo_cd.applications.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app"
            ],
        )

    def test_retrieve_diff(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"changes":[{"path_segments":["sample"]}],"group":"sample","kind":"sample","name":"sample","namespace":"sample","secret":true,"truncated":false}],"truncated":true}',
        )
        call(
            client.argo_cd.applications.retrieve_diff,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/diff"
            ],
        )

    def test_pause(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}',
        )
        call(
            client.argo_cd.applications.pause,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            body=decode(ArgocdPauseRequest, '{"reason":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/pause"
            ],
        )

    def test_refresh(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.argo_cd.applications.refresh,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            body=decode(ArgocdRefreshRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/refresh"
            ],
        )

    def test_resume(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}',
        )
        call(
            client.argo_cd.applications.resume,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            body=decode(ArgocdResumeRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/resume"
            ],
        )

    def test_sync(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}',
        )
        call(
            client.argo_cd.applications.sync,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            body=decode(ArgocdSyncRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/sync"
            ],
        )
