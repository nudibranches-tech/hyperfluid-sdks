# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    TestOciLoginRequestBody,
    PatchContainerAppRequestBody,
    PatchContainerAppCrdRequestBody,
    CreateContainerAppCrdRequestBody,
    TestImagePullRequestBody,
)

from perseid_mock import call, decode, mock


class ContainerAppsTest(unittest.TestCase):
    def test_list_caas_resource_tiers(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"tiers":[{"bonus_cpu_millis":-9007199254740993,"cpu_limit_millis":-9007199254740993,"cpu_request_millis":9007199254740993,"entitlement_cpu_millis":9007199254740993,"memory":"sample","tier":"nano"}]}',
        )
        call(client.container_apps.list_caas_resource_tiers)
        self.assertEqual(requests, ["GET /api/v1/caas/resource-tiers"])

    def test_test_oci_login(self) -> None:
        client, requests = mock(200, "application/json", '{"ok":true}')
        call(
            client.container_apps.test_oci_login,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                TestOciLoginRequestBody,
                '{"password":"sample","registry_url":"sample","username":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-oci-login"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","ram_mib":-2147483648,"replicas":-2147483648,"slug":"sample","storage_gib":-123456789,"tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","updated_ready_replicas":123456789,"updated_replicas":-2147483648,"vcpu_millis":-123456789}',
        )
        call(
            client.container_apps.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","ram_mib":-2147483648,"replicas":-2147483648,"slug":"sample","storage_gib":-123456789,"tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","updated_ready_replicas":123456789,"updated_replicas":-2147483648,"vcpu_millis":-123456789}',
        )
        call(
            client.container_apps.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchContainerAppRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_refs":[{"bucket_name":"sample","env_var_name":"sample","field":"accessKeyId"}],"custom_domains":[{"fqdn":"sample","tls_mode":"sample"}],"enabled":true,"env":[{"name":"sample","value":"sample"}],"expose_to_internet":false,"file_mounts":[{"mount_path":"sample","source":{"type":"Inline","content":"sample"}}],"image_pull_secrets":["sample"],"image_repository":"sample","image_tag":"sample","persistence":[{"mount_path":"sample","name":"sample","size":"sample"}],"ports":[{"container_port":2147483647,"primary":true,"protocol":"UDP"}],"replicas":123456789,"resource_mode":"manual","resource_version":"sample","secret_refs":[{"env_var_name":"sample","secret_name":"sample"}],"tag_is_floating":true}',
        )
        call(
            client.container_apps.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps.update_crd,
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

    def test_crd_restart(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps.crd_restart,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd/restart"
            ],
        )

    def test_list_logs(self) -> None:
        client, requests = mock(200, "text/event-stream", "data: sample\n\n")
        for _ in call(
            client.container_apps.list_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        ):
            pass
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"
            ],
        )

    def test_list_pods(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"image":"sample","name":"sample","phase":"sample","ready":false,"restarts":2147483647}]',
        )
        call(
            client.container_apps.list_pods,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods"
            ],
        )

    def test_list_pod_logs(self) -> None:
        client, requests = mock(200, "text/event-stream", "data: sample\n\n")
        for _ in call(
            client.container_apps.list_pod_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pod_name",
        ):
            pass
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods/pod_name/logs"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","ram_mib":-2147483648,"replicas":-2147483648,"slug":"sample","storage_gib":-123456789,"tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","updated_ready_replicas":123456789,"updated_replicas":-2147483648,"vcpu_millis":-123456789}]',
        )
        call(
            client.container_apps.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateContainerAppCrdRequestBody,
                '{"enabled":false,"image_repository":"sample","image_tag":"sample","name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/crd"
            ],
        )

    def test_test_image_pull(self) -> None:
        client, requests = mock(200, "application/json", '{"ok":true}')
        call(
            client.container_apps.test_image_pull,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                TestImagePullRequestBody,
                '{"image_repository":"sample","image_tag":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-image-pull"
            ],
        )
