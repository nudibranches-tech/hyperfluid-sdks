// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","record":{"verdict":"confirmed","conditions":[{"description":"sample","kind":"system_configuration"}],"confidence":{"reason":"sample","score":"medium"},"description":"sample","evidence":[{"description":"sample","file":"sample","line":-9007199254740993}],"execution":{"attacker_perspective":"sample","instructions":["sample"],"observed_result":"sample","payloads":["sample"]},"fingerprint":"sample","intended_behavior":"sample","remediation":{"strategy":"sample"},"root_cause":"sample","severity":{"impact":{"reason":"sample","score":"critical"},"likelihood":{"reason":"sample","score":"informational"},"overall_severity":"medium"},"title":"sample","trace":[{"description":"sample","file":"sample","kind":"entrypoint","line":9007199254740993,"scope":"sample"}]},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","title":"sample","verdict":"rejected"}]"#,
    );
    client
        .red_team()
        .runs()
        .findings()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/findings"]);
}

#[tokio::test]
async fn retrieve_code_handoff() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"finding_id":"00000000-0000-0000-0000-000000000000","prompt":"sample","repository_provider":"sample","repository_url":"sample","run_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .red_team()
        .runs()
        .findings()
        .retrieve_code_handoff(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/code-handoff"]);
}
