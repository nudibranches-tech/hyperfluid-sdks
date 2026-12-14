# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import EditPlanRequest, GeneratePlanRequest

from perseid_mock import call, decode, mock


class YggdrasilChangesPlanTest(unittest.TestCase):
    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"retype_field"}],"edges":[{"from":"sample","op":"add","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"add"}],"layers":["code"],"node":"sample"}],"v":-2147483648},"hash":"sample","invariants":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}],"notes":[{"about":["sample"],"id":"sample","source":"ai","text":"sample"}],"plan_id":"00000000-0000-0000-0000-000000000000","revision":123456789,"scope":"cross_boundary","source":"ai","stale":false,"tasks":[{"executor":{"kind":"human"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key":"sample","status":"cancelled"}]}',
        )
        call(
            client.yggdrasil.changes.plan.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                EditPlanRequest,
                '{"doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"add_field"}],"edges":[{"from":"sample","op":"remove","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"remove"}],"layers":["functional"],"node":"sample"}],"v":123456789},"expected_hash":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "text/event-stream",
            'data: {"type":"capability","purpose":"sample","slug":"sample","title":"sample"}\n\n',
        )
        for _ in call(
            client.yggdrasil.changes.plan.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(GeneratePlanRequest, "{}"),
        ):
            pass
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan"
            ],
        )

    def test_keep(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"retype_field"}],"edges":[{"from":"sample","op":"add","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"add"}],"layers":["code"],"node":"sample"}],"v":-2147483648},"hash":"sample","invariants":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}],"notes":[{"about":["sample"],"id":"sample","source":"ai","text":"sample"}],"plan_id":"00000000-0000-0000-0000-000000000000","revision":123456789,"scope":"cross_boundary","source":"ai","stale":false,"tasks":[{"executor":{"kind":"human"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key":"sample","status":"cancelled"}]}',
        )
        call(
            client.yggdrasil.changes.plan.keep,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan/keep"
            ],
        )
