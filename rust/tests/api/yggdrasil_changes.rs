// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn approve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client.yggdrasil().changes().approve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::ApproveChangeRequest>(r#"{"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/approvals"]);
}

#[tokio::test]
async fn close() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .close(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/close"]);
}

#[tokio::test]
async fn create_comment() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .create_comment(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CommentRequest>(r#"{"body":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/comments"]);
}

#[tokio::test]
async fn retrieve_compare() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ahead":-2147483648,"behind":-2147483648,"commits":[{"author_email":"alice@example.com","author_name":"sample","console_write":false,"message":"sample","sha":"sample","subject":"sample"}],"files":[{"path":"sample","status":"modified"}],"head":"sample","root":"sample"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .retrieve_compare(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/compare"]);
}

#[tokio::test]
async fn retrieve_design() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"after":{"commit_sha":"sample"},"before":{"commit_sha":"sample"},"change":{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","number":-2147483648},"rows":[{"changed":true,"findings_fixed":[{"check":"sample","message":"sample"}],"findings_new":[{"check":"sample","message":"sample"}],"screen_id":"sample","screen_key":"sample","state":"sample","status":"unchanged","width":123456789}],"screens":[{"id":"sample","key":"sample","title":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .changes()
        .retrieve_design(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/design"]);
}

#[tokio::test]
async fn merge() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .merge(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/merge"]);
}

#[tokio::test]
async fn preview_draft() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .yggdrasil()
        .changes()
        .preview_draft(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/draft"]);
}

#[tokio::test]
async fn preview_frame() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"checked_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .preview_frame(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/frame"]);
}

#[tokio::test]
async fn preview_start() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"app_slug":"sample","can_start":true,"can_stop":false,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","change_status":"open","number":-2147483648,"state":{"power":"starting"},"title":"sample"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .preview_start(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/start"]);
}

#[tokio::test]
async fn preview_stop() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"app_slug":"sample","can_start":true,"can_stop":false,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","change_status":"open","number":-2147483648,"state":{"power":"starting"},"title":"sample"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .preview_stop(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/stop"]);
}

#[tokio::test]
async fn retrieve_readiness() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"blockers":["sample"],"can_put_in_use":true,"checks":{"access_not_enforced":123456789,"examples":-2147483648,"failing":123456789,"not_tested":-123456789,"passing":2147483647,"rules_not_covered":-2147483648},"evaluation":{"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":9007199254740993,"resources":[{"id":"sample","kind":"model"}]},"needed":[{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-2147483648}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}]},"gate":{"items":[{"approved_by":[{"at":"2024-03-15T10:30:45.123+02:00","name":"sample","user_id":"00000000-0000-0000-0000-000000000000"}],"met":true,"needed":{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789}}],"subject_hash":"sample"},"needs":["sample"]}"#,
    );
    client
        .yggdrasil()
        .changes()
        .retrieve_readiness(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/readiness"]);
}

#[tokio::test]
async fn create_request_change() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client.yggdrasil().changes().create_request_change("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::RequestChangesRequest>(r#"{"body":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","subject_hash":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/request-changes"]);
}

#[tokio::test]
async fn ship() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"change":{"also":[{"step":"fix_build","who":[{"kind":"user"}]}],"approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":true,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-2147483648,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}],"can_merge":false,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["00000000-0000-0000-0000-000000000000"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"fix","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"draft","title":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"remove"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"plan","who":[{"kind":"group"}]},"runs":[{"attempt":-123456789,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":true,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"taken_over","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":9007199254740993}],"scope":"cross_boundary"},"reached":"promote"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .ship(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/ship"]);
}

#[tokio::test]
async fn submit() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .submit(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/submit"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/update"]);
}

#[tokio::test]
async fn withdraw() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .withdraw(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/withdraw"]);
}
