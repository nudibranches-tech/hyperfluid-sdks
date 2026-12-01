# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    PatchContainerAppCrdRequestBody,
    CreateContainerAppCrdRequestBody,
)

from perseid_mock import call, decode, mock


class ContainerAppsCrdTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_refs":[{"bucket_name":"sample","env_var_name":"sample","field":"bucket"}],"custom_domains":[{"fqdn":"sample","tls_mode":"sample"}],"enabled":true,"env":[{"name":"sample","value":"sample"}],"expose_to_internet":false,"file_mounts":[{"mount_path":"sample","source":{"type":"Inline","content":"sample"}}],"image_pull_secrets":["sample"],"image_repository":"sample","image_tag":"sample","persistence":[{"access":"perReplica","mount_path":"sample","name":"sample","size":"sample"}],"ports":[{"container_port":2147483647,"primary":true,"protocol":"SCTP"}],"replicas":-2147483648,"resource_mode":"advisory","resource_version":"sample","secret_refs":[{"env_var_name":"sample","secret_name":"sample"}],"tag_is_floating":true}',
        )
        call(
            client.container_apps.crd.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps.crd.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps.crd.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchContainerAppCrdRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_restart(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps.crd.restart,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd/restart"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps.crd.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateContainerAppCrdRequestBody, '{"enabled":true,"name":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/crd"
            ],
        )
