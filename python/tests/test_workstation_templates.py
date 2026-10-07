# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from hyperfluid.models import (
    CreateWorkstationTemplateRequest,
    UpdateWorkstationTemplateRequest,
)

from perseid_mock import call, decode, mock


class WorkstationTemplatesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}]',
        )
        call(client.workstation_templates.list)
        self.assertEqual(requests, ["GET /api/workstation-templates"])

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}',
        )
        call(
            client.workstation_templates.create,
            body=decode(
                CreateWorkstationTemplateRequest,
                '{"baseImage":"sample","displayName":"sample","organizationId":"00000000-0000-0000-0000-000000000000","scope":"user","version":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/workstation-templates"])

    def test_list_vetted_bases(self) -> None:
        client, requests = mock(200, "application/json", '[{"image":"sample"}]')
        call(client.workstation_templates.list_vetted_bases)
        self.assertEqual(requests, ["GET /api/workstation-templates/vetted-bases"])

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}',
        )
        call(client.workstation_templates.retrieve, "name")
        self.assertEqual(requests, ["GET /api/workstation-templates/name"])

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}',
        )
        call(
            client.workstation_templates.update,
            "name",
            body=decode(UpdateWorkstationTemplateRequest, "{}"),
        )
        self.assertEqual(requests, ["PUT /api/workstation-templates/name"])

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(client.workstation_templates.delete, "name")
        self.assertEqual(requests, ["DELETE /api/workstation-templates/name"])
