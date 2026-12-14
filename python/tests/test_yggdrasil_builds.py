# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class YggdrasilBuildsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"build":{"commit_sha":"sample","covered_shas":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","digests":{"alpha":"sample"},"id":"00000000-0000-0000-0000-000000000000","product_id":"00000000-0000-0000-0000-000000000000","status":"waiting","tests":[{"name":"sample","state":"passed"}]},"issues":["sample"],"items":[{"id":"sample","key":"sample","kind":"entity","title":"sample"}],"log_sections":[{"line":2147483647,"lines":-123456789,"step":"image"}]}',
        )
        call(
            client.yggdrasil.builds.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_capture(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"findings":-2147483648,"mode":"screens","not_captured":-2147483648,"renders":2147483647,"requested_at":"2024-03-15T10:30:45.123+02:00","screens":-2147483648,"status":"failed"}',
        )
        call(
            client.yggdrasil.builds.capture,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/capture"
            ],
        )

    def test_retrieve_log(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"build_id":"00000000-0000-0000-0000-000000000000","from":123456789,"lines":["sample"],"sections":[{"line":-2147483648,"lines":-2147483648,"step":"image"}],"to":-2147483648,"total":2147483647}',
        )
        call(
            client.yggdrasil.builds.retrieve_log,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/log"
            ],
        )

    def test_retrieve_render(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        with call(
            client.yggdrasil.builds.retrieve_render,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "screen",
            "state",
            "file",
        ) as response:
            self.assertEqual(response.read(), b"sample")
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/renders/screen/state/file"
            ],
        )
