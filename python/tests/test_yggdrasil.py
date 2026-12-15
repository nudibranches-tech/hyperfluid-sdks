# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdateTaskRequest, SaveProductDraftRequest

from perseid_mock import call, decode, mock


class YggdrasilTest(unittest.TestCase):
    def test_wake_app(self) -> None:
        client, requests = mock(200, "application/json", '{"awake":false}')
        call(
            client.yggdrasil.wake_app,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake"
            ],
        )

    def test_retrieve_home(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_change_settings":false,"can_create_team":true,"nodes":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"products":[{"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":123456789,"not_tested":-2147483648,"passing":-2147483648,"rules_not_covered":-2147483648},"id":"00000000-0000-0000-0000-000000000000","name":"sample","needs_owner":true,"open_work":-123456789,"slug":"sample"}],"settings":{"preset":"organisation"},"suggest_solo":true,"teams":[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample"}]}',
        )
        call(
            client.yggdrasil.retrieve_home,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/home"
            ],
        )

    def test_retrieve_inbox(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"kind":"sign_off","mine":true,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","product_name":"sample","step":"stage","who":[{"kind":"group"}]}],"next":[{"kind":"failing","mine":true,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","product_name":"sample","step":"update_plan","who":[{"kind":"ai"}]}],"unread":[{"product_id":"00000000-0000-0000-0000-000000000000","product_name":"sample"}]}',
        )
        call(
            client.yggdrasil.retrieve_inbox,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/inbox"
            ],
        )

    def test_update_plan_task(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"retype_field"}],"edges":[{"from":"sample","op":"add","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"add"}],"layers":["code"],"node":"sample"}],"v":-2147483648},"hash":"sample","invariants":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}],"notes":[{"about":["sample"],"id":"sample","source":"ai","text":"sample"}],"plan_id":"00000000-0000-0000-0000-000000000000","revision":123456789,"scope":"cross_boundary","source":"ai","stale":false,"tasks":[{"executor":{"kind":"human"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key":"sample","status":"cancelled"}]}',
        )
        call(
            client.yggdrasil.update_plan_task,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateTaskRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/plan-tasks/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_portfolio(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"apps":[{"changing":false,"health":{"state":"down"},"model_purposes":["sample"],"name":"sample","product_id":"00000000-0000-0000-0000-000000000000","slug":"sample","unread":false,"uses":["model"]}],"counts":{"changing":-123456789,"in_use":-123456789,"waiting_approval":-123456789}}',
        )
        call(
            client.yggdrasil.retrieve_portfolio,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/portfolio"
            ],
        )

    def test_retrieve_product_draft(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.yggdrasil.retrieve_product_draft,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"
            ],
        )

    def test_update_product_draft(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","form":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"id":"00000000-0000-0000-0000-000000000000","name":"sample","saved_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.yggdrasil.update_product_draft,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SaveProductDraftRequest,
                '{"form":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"
            ],
        )

    def test_delete_product_draft(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.yggdrasil.delete_product_draft,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"
            ],
        )

    def test_retrieve_readiness(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"blocking":false,"can_fix":false,"code":"sample","text":"sample"}],"ready":false}',
        )
        call(
            client.yggdrasil.retrieve_readiness,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/readiness"
            ],
        )

    def test_list_templates(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"id":"sample","name":"sample","parts":[{"health":"sample","kind":"job","name":"sample","port":-2147483648,"runtime":"sample"}],"sign_in":false}]',
        )
        call(
            client.yggdrasil.list_templates,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/templates"
            ],
        )
