// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}"#,
    );
    client
        .yggdrasil()
        .products()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .yggdrasil()
        .products()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}"#,
    );
    client
        .yggdrasil()
        .products()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateProductRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn retrieve_architecture() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"deployments":[{"place":"preview","ready":false}],"facts":{"commit_sha":"sample","databases":[{"declared_in":{"source":"release"},"engine":"sqlite","engine_from":{"source":"platform"},"id":"sample","name":"sample","part":"sample","tables":[{"columns":[{"added_in":"sample","name":"sample"}],"created_in":"sample","name":"sample"}]}],"issues":["sample"],"links":[{"declared_in":{"source":"dockerfile"},"from":"sample","kind":"uses","to":"sample"}],"migrations":[{"name":"sample","path":"sample","sql":"sample","tables":["sample"]}],"parts":[{"slug":"sample"}],"resources":[{"declared_in":{"source":"spec"},"id":"sample","kind":"secret","name":"sample","part":"sample"}],"volumes":[{"backed_up":false,"declared_in":{"source":"platform"},"mount_path":"sample","name":"sample","part":"sample"}]},"guardrails":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}]}"#,
    );
    client
        .yggdrasil()
        .products()
        .retrieve_architecture(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/architecture"]);
}

#[tokio::test]
async fn retrieve_builder_egress() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allowed":["sample"],"may_allow":true}"#,
    );
    client
        .yggdrasil()
        .products()
        .retrieve_builder_egress(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress"]);
}

#[tokio::test]
async fn update_builder_egress() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allowed":["sample"],"may_allow":true}"#,
    );
    client
        .yggdrasil()
        .products()
        .update_builder_egress(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetBuilderEgressRequest>(r#"{"fqdns":["sample"]}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress"]);
}

#[tokio::test]
async fn builder_egress() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allowed":["sample"],"may_allow":true}"#,
    );
    client
        .yggdrasil()
        .products()
        .builder_egress(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AllowBuilderEgressRequest>(r#"{"fqdn":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress"]);
}

#[tokio::test]
async fn create_change() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","nothing_to_change":true,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-123456789,"status":"queued","steps":[{"state":"todo","title":"sample"}],"task_keys":["sample"],"tokens_in":9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client
        .yggdrasil()
        .products()
        .create_change(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateChangeRequest>(
                r#"{"start_from":"current","title":"sample","why":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes"]);
}

#[tokio::test]
async fn create_check() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}"#,
    );
    client
        .yggdrasil()
        .products()
        .create_check(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/checks"]);
}

#[tokio::test]
async fn describe() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"change_id":"00000000-0000-0000-0000-000000000000","number":123456789}"#,
    );
    client
        .yggdrasil()
        .products()
        .describe(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DescribeRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe"]);
}

#[tokio::test]
async fn update_draft() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}"#,
    );
    client
        .yggdrasil()
        .products()
        .update_draft(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetDraftRequest>(
                r#"{"change_id":"00000000-0000-0000-0000-000000000000"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/draft"]);
}

#[tokio::test]
async fn create_edit() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"change":{"also":[{"step":"fix_build","who":[{"kind":"user"}]}],"approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":true,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-2147483648,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}],"can_merge":false,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["00000000-0000-0000-0000-000000000000"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"fix","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"draft","title":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"remove"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"plan","who":[{"kind":"group"}]},"runs":[{"attempt":-123456789,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":true,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-2147483648,"status":"running","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"cross_boundary"},"created":true}"#,
    );
    client
        .yggdrasil()
        .products()
        .create_edit(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SpecEditRequest>(
                r#"{"edits":[{"capability":"sample","kind":"decision","op":"add"}]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/edits"]);
}

#[tokio::test]
async fn list_events() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","carried":["00000000-0000-0000-0000-000000000000"],"data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"truncated":true}"#,
    );
    client
        .yggdrasil()
        .products()
        .list_events(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"]);
}

#[tokio::test]
async fn forge_access() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"url":"sample"}"#);
    client
        .yggdrasil()
        .products()
        .forge_access(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ForgeAccessRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/forge-access"]);
}

#[tokio::test]
async fn list_next_versions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"spec":{"capabilities":[{"slug":"sample","title":"sample"}]},"version":{"capabilities":["sample"],"n":-123456789,"title":"sample"}}]"#,
    );
    client
        .yggdrasil()
        .products()
        .list_next_versions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/next-versions"]);
}

#[tokio::test]
async fn export_openspec() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    assert_eq!(
        &client
            .yggdrasil()
            .products()
            .export_openspec(
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                None
            )
            .await
            .unwrap()
            .bytes()
            .await
            .unwrap()[..],
        r#"sample"#.as_bytes()
    );
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/openspec"]);
}

#[tokio::test]
async fn retrieve_people() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"people":[{"roles":["technical_team"],"user_id":"00000000-0000-0000-0000-000000000000"}]}"#,
    );
    client
        .yggdrasil()
        .products()
        .retrieve_people(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/people"]);
}

#[tokio::test]
async fn list_previews() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"app_slug":"sample","can_start":true,"can_stop":false,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","change_status":"open","number":-2147483648,"state":{"power":"starting"},"title":"sample"}]"#,
    );
    client
        .yggdrasil()
        .products()
        .list_previews(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/previews"]);
}

#[tokio::test]
async fn list_resource_kinds() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"kinds":[{"attachable":false,"config":[{"key":"sample","what":"sample"}],"kind":"secret","offered":false,"removal":"retain","summary":"sample"}],"models":[{"id":"sample","platform_hosted":false,"purposes":["sample"]}],"name_prefix":"sample"}"#,
    );
    client
        .yggdrasil()
        .products()
        .list_resource_kinds(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-kinds"]);
}

#[tokio::test]
async fn retrieve_spec() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"capabilities":[{"name":"sample"}],"commit_sha":"sample","drift":["sample"],"edges":[{"from":"sample","to":"sample","type":"stores_in"}],"examples":[{"evidence":"failing","id":"sample","state":"checked"}],"files":[{"content":"sample","path":"sample"}],"interfaces":[{"document":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"key":"sample","version":"sample","visibility":"group"}],"issues":["sample"],"items":[{"hash":"sample","key":"sample","layer":"technical","path":"sample","title":"sample"}],"origins":[{"history":[{"at":"2024-03-15T10:30:45.123+02:00","op":"remove","version":-2147483648}],"key":"sample"}],"parts":[{"part":{"kind":"service","name":"sample","path":"sample","slug":"sample"},"spec":{}}],"resources":[{"id":"sample","kind":"postgres","name":"sample","part":"sample"}],"spec":{},"spec_hash":"sample","versions":[-2147483648]}"#,
    );
    client
        .yggdrasil()
        .products()
        .retrieve_spec(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/spec"]);
}
