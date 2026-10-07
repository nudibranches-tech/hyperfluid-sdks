# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateSkillRegistryRequest,
    UpdateSkillRegistryRequest,
    CreateSkillRequest,
    UpdateSkillRequest,
)

from perseid_mock import call, decode, mock


class DevWorkstationsSkillRegistriesTest(unittest.TestCase):
    def test_list_dev_harbor_skill_registries(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"auto_attach":false,"has_root_doc":true,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"harbor","skill_count":9007199254740993}]',
        )
        call(
            client.dev_workstations_skill_registries.list_dev_harbor_skill_registries,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"
            ],
        )

    def test_create_dev_harbor_skill_registry(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}',
        )
        call(
            client.dev_workstations_skill_registries.create_dev_harbor_skill_registry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateSkillRegistryRequest, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"
            ],
        )

    def test_retrieve_dev_harbor_skill_registry_platform(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}',
        )
        call(
            client.dev_workstations_skill_registries.retrieve_dev_harbor_skill_registry_platform,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/platform/name"
            ],
        )

    def test_retrieve_dev_harbor_skill_registry(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}',
        )
        call(
            client.dev_workstations_skill_registries.retrieve_dev_harbor_skill_registry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_dev_harbor_skill_registry(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_skill_registries.delete_dev_harbor_skill_registry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_dev_harbor_skill_registry(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}',
        )
        call(
            client.dev_workstations_skill_registries.update_dev_harbor_skill_registry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateSkillRegistryRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_create_dev_harbor_skill_registry_skill(self) -> None:
        client, requests = mock(
            200, "application/json", '{"content":"sample","name":"sample"}'
        )
        call(
            client.dev_workstations_skill_registries.create_dev_harbor_skill_registry_skill,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateSkillRequest, '{"content":"sample","name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills"
            ],
        )

    def test_delete_dev_harbor_skill_registry_skill(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_skill_registries.delete_dev_harbor_skill_registry_skill,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_dev_harbor_skill_registry_skill(self) -> None:
        client, requests = mock(
            200, "application/json", '{"content":"sample","name":"sample"}'
        )
        call(
            client.dev_workstations_skill_registries.update_dev_harbor_skill_registry_skill,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateSkillRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
