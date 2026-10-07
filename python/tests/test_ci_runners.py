# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class CiRunnersTest(unittest.TestCase):
    def test_list_runner_flavors(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"custom_bounds":{"cpu_max":"sample","cpu_min":"sample","disk_max":"sample","disk_min":"sample","memory_max":"sample","memory_min":"sample"},"default_flavor":"c2","flavors":[{"flavor":"c2","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"}}]}',
        )
        call(client.ci_runners.list_runner_flavors)
        self.assertEqual(requests, ["GET /api/v1/ci/runner-flavors"])
