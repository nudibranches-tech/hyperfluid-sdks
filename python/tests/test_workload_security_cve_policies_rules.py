# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CveRuleInput

from perseid_mock import call, decode, mock


class WorkloadSecurityCvePoliciesRulesTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"actions":["block_deploy"],"alert_level":"warning","conditions":{},"enabled":false,"grace_minutes":2147483647,"id":"sample","mode":"enforce","name":"sample","origin":"platform"}',
        )
        call(
            client.workload_security.cve_policies.rules.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CveRuleInput,
                '{"actions":["block_deploy"],"conditions":{},"mode":"enforce","name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"actions":["block_deploy"],"alert_level":"warning","conditions":{},"enabled":false,"grace_minutes":2147483647,"id":"sample","mode":"enforce","name":"sample","origin":"platform"}',
        )
        call(
            client.workload_security.cve_policies.rules.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CveRuleInput,
                '{"actions":["block_deploy"],"conditions":{},"mode":"enforce","name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.workload_security.cve_policies.rules.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
