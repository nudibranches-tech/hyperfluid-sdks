// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}]"#,
    );
    client
        .red_team()
        .findings()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"identity":{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"},"occurrences":[{"fingerprint":"sample","id":"00000000-0000-0000-0000-000000000000","record":{"verdict":"confirmed","conditions":[{"description":"sample","kind":"user_interaction"}],"confidence":{"reason":"sample","score":"medium"},"description":"sample","evidence":[{"description":"sample","file":"sample","line":-9007199254740993}],"execution":{"attacker_perspective":"sample","instructions":["sample"],"observed_result":"sample","payloads":["sample"]},"fingerprint":"sample","intended_behavior":"sample","remediation":{"strategy":"sample"},"root_cause":"sample","severity":{"impact":{"reason":"sample","score":"informational"},"likelihood":{"reason":"sample","score":"critical"},"overall_severity":"medium"},"title":"sample","trace":[{"description":"sample","file":"sample","kind":"sink","line":-9007199254740993,"scope":"sample"}]},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","title":"sample","verdict":"needs_validation"}]}"#,
    );
    client
        .red_team()
        .findings()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_events() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"actor_kind":"system","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","identity_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"verdict_change","to_state":"fixed"}]"#,
    );
    client
        .red_team()
        .findings()
        .list_events(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"]);
}

#[tokio::test]
async fn update_owner_validation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}"#,
    );
    client
        .red_team()
        .findings()
        .update_owner_validation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::RedTeamOwnerValidationRequest>(r#"{"validated":true}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/owner-validation"]);
}

#[tokio::test]
async fn retest() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}"#,
    );
    client
        .red_team()
        .findings()
        .retest(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/retest"]);
}

#[tokio::test]
async fn update_triage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}"#,
    );
    client
        .red_team()
        .findings()
        .update_triage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::RedTeamTriageRequest>(r#"{"state":"false_positive"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/triage"]);
}
