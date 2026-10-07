# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class SapienceResourcesTest(unittest.TestCase):
    def test_list_organization_sapience_gpu_resources(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"nodes":[{"allocatable":-123456789,"allocated":-2147483648,"capacity":2147483647,"consumers":[{"gpu_count":123456789,"redacted":true}],"free":-2147483648,"gpu_resource_key":"sample","node_name":"sample","schedulable":false,"taints":["sample"]}],"summary":{"allocated":-123456789,"free":-123456789,"node_count":-123456789,"product_models":["sample"],"schedulable_count":2147483647,"total":123456789}}',
        )
        call(
            client.sapience_resources.list_organization_sapience_gpu_resources,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/gpu-resources"
            ],
        )
