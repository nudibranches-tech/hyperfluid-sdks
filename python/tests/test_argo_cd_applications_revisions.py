# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ArgocdChangeRevisionRequest

from perseid_mock import call, decode, mock


class ArgoCdApplicationsRevisionsTest(unittest.TestCase):
    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}',
        )
        call(
            client.argo_cd.applications.revisions.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            body=decode(ArgocdChangeRevisionRequest, '{"revision":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revision"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branches":["sample"],"current":"sample","kind":"helm","listable":true,"tags":["sample"],"versions":["sample"]}',
        )
        call(
            client.argo_cd.applications.revisions.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revisions"
            ],
        )
