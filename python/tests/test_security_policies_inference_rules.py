# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetInferenceRulesBody

from perseid_mock import call, decode, mock


class SecurityPoliciesInferenceRulesTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"available":false,"known_certifications":["sample"],"platform_certifications":["sample"],"rules":[{"default_value":{"type":"bool","value":false},"own_value":{"type":"bool","value":true},"platform_scoped":true,"policy":"container_apps_git_auto_sync","requires":["crd_docs"],"source":"organization","value":{"type":"bool","value":false}}],"tag_requirements":[{"certifications":["sample"],"tag":"sample"}]}',
        )
        call(
            client.security_policies.inference_rules.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"available":false,"known_certifications":["sample"],"platform_certifications":["sample"],"rules":[{"default_value":{"type":"bool","value":false},"own_value":{"type":"bool","value":true},"platform_scoped":true,"policy":"container_apps_git_auto_sync","requires":["crd_docs"],"source":"organization","value":{"type":"bool","value":false}}],"tag_requirements":[{"certifications":["sample"],"tag":"sample"}]}',
        )
        call(
            client.security_policies.inference_rules.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetInferenceRulesBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules"
            ],
        )
