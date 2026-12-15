# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    UpdateProductRequest,
    SetBuilderEgressRequest,
    AllowBuilderEgressRequest,
    CreateChangeRequest,
    DescribeRequest,
    SetDraftRequest,
    SpecEditRequest,
    ForgeAccessRequest,
)

from perseid_mock import call, decode, mock


class YggdrasilProductsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}',
        )
        call(
            client.yggdrasil.products.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.yggdrasil.products.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}',
        )
        call(
            client.yggdrasil.products.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateProductRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_architecture(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"deployments":[{"place":"preview","ready":false}],"facts":{"commit_sha":"sample","databases":[{"declared_in":{"source":"release"},"engine":"sqlite","engine_from":{"source":"platform"},"id":"sample","name":"sample","part":"sample","tables":[{"columns":[{"added_in":"sample","name":"sample"}],"created_in":"sample","name":"sample"}]}],"issues":["sample"],"links":[{"declared_in":{"source":"dockerfile"},"from":"sample","kind":"uses","to":"sample"}],"migrations":[{"name":"sample","path":"sample","sql":"sample","tables":["sample"]}],"parts":[{"slug":"sample"}],"resources":[{"declared_in":{"source":"spec"},"id":"sample","kind":"secret","name":"sample","part":"sample"}],"volumes":[{"backed_up":false,"declared_in":{"source":"platform"},"mount_path":"sample","name":"sample","part":"sample"}]},"guardrails":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}]}',
        )
        call(
            client.yggdrasil.products.retrieve_architecture,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/architecture"
            ],
        )

    def test_retrieve_builder_egress(self) -> None:
        client, requests = mock(
            200, "application/json", '{"allowed":["sample"],"may_allow":true}'
        )
        call(
            client.yggdrasil.products.retrieve_builder_egress,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress"
            ],
        )

    def test_update_builder_egress(self) -> None:
        client, requests = mock(
            200, "application/json", '{"allowed":["sample"],"may_allow":true}'
        )
        call(
            client.yggdrasil.products.update_builder_egress,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetBuilderEgressRequest, '{"fqdns":["sample"]}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress"
            ],
        )

    def test_builder_egress(self) -> None:
        client, requests = mock(
            200, "application/json", '{"allowed":["sample"],"may_allow":true}'
        )
        call(
            client.yggdrasil.products.builder_egress,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AllowBuilderEgressRequest, '{"fqdn":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress"
            ],
        )

    def test_create_change(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","nothing_to_change":true,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-123456789,"status":"queued","steps":[{"state":"todo","title":"sample"}],"task_keys":["sample"],"tokens_in":9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
        )
        call(
            client.yggdrasil.products.create_change,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateChangeRequest,
                '{"start_from":"current","title":"sample","why":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes"
            ],
        )

    def test_create_check(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}',
        )
        call(
            client.yggdrasil.products.create_check,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/checks"
            ],
        )

    def test_describe(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"change_id":"00000000-0000-0000-0000-000000000000","number":123456789}',
        )
        call(
            client.yggdrasil.products.describe,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DescribeRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe"
            ],
        )

    def test_update_draft(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}',
        )
        call(
            client.yggdrasil.products.update_draft,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetDraftRequest, '{"change_id":"00000000-0000-0000-0000-000000000000"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/draft"
            ],
        )

    def test_create_edit(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"change":{"also":[{"step":"fix_build","who":[{"kind":"user"}]}],"approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":true,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-2147483648,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}],"can_merge":false,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["00000000-0000-0000-0000-000000000000"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"fix","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"draft","title":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"remove"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"plan","who":[{"kind":"group"}]},"runs":[{"attempt":-123456789,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":true,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-2147483648,"status":"running","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"cross_boundary"},"created":true}',
        )
        call(
            client.yggdrasil.products.create_edit,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SpecEditRequest,
                '{"edits":[{"capability":"sample","kind":"decision","op":"add"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/edits"
            ],
        )

    def test_list_events(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","carried":["00000000-0000-0000-0000-000000000000"],"data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"truncated":true}',
        )
        call(
            client.yggdrasil.products.list_events,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"
            ],
        )

    def test_forge_access(self) -> None:
        client, requests = mock(200, "application/json", '{"url":"sample"}')
        call(
            client.yggdrasil.products.forge_access,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ForgeAccessRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/forge-access"
            ],
        )

    def test_list_next_versions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"spec":{"capabilities":[{"slug":"sample","title":"sample"}]},"version":{"capabilities":["sample"],"n":-123456789,"title":"sample"}}]',
        )
        call(
            client.yggdrasil.products.list_next_versions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/next-versions"
            ],
        )

    def test_export_openspec(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        with call(
            client.yggdrasil.products.export_openspec,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        ) as response:
            self.assertEqual(response.read(), b"sample")
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/openspec"
            ],
        )

    def test_retrieve_people(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"people":[{"roles":["technical_team"],"user_id":"00000000-0000-0000-0000-000000000000"}]}',
        )
        call(
            client.yggdrasil.products.retrieve_people,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/people"
            ],
        )

    def test_list_previews(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"app_slug":"sample","can_start":true,"can_stop":false,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","change_status":"open","number":-2147483648,"state":{"power":"starting"},"title":"sample"}]',
        )
        call(
            client.yggdrasil.products.list_previews,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/previews"
            ],
        )

    def test_list_resource_kinds(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"kinds":[{"attachable":false,"config":[{"key":"sample","what":"sample"}],"kind":"secret","offered":false,"removal":"retain","summary":"sample"}],"models":[{"id":"sample","platform_hosted":false,"purposes":["sample"]}],"name_prefix":"sample"}',
        )
        call(
            client.yggdrasil.products.list_resource_kinds,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-kinds"
            ],
        )

    def test_retrieve_spec(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"capabilities":[{"name":"sample"}],"commit_sha":"sample","drift":["sample"],"edges":[{"from":"sample","to":"sample","type":"stores_in"}],"examples":[{"evidence":"failing","id":"sample","state":"checked"}],"files":[{"content":"sample","path":"sample"}],"interfaces":[{"document":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"key":"sample","version":"sample","visibility":"group"}],"issues":["sample"],"items":[{"hash":"sample","key":"sample","layer":"technical","path":"sample","title":"sample"}],"origins":[{"history":[{"at":"2024-03-15T10:30:45.123+02:00","op":"remove","version":-2147483648}],"key":"sample"}],"parts":[{"part":{"kind":"service","name":"sample","path":"sample","slug":"sample"},"spec":{}}],"resources":[{"id":"sample","kind":"postgres","name":"sample","part":"sample"}],"spec":{},"spec_hash":"sample","versions":[-2147483648]}',
        )
        call(
            client.yggdrasil.products.retrieve_spec,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/spec"
            ],
        )
