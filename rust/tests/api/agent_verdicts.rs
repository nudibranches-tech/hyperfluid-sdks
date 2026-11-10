// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"active":false,"created_at":"2024-03-15T10:30:45.123+02:00","evidence":{"rule":"looping_agent","count":123456789,"fingerprint":"sample","threshold":-123456789,"window_end":"2024-03-15T10:30:45.123+02:00","window_start":"2023-12-31T23:59:59.999-05:30"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","rule":"looping_agent","service_account_id":"00000000-0000-0000-0000-000000000000"}]"#,
    );
    client
        .agent_verdicts()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts"]
    );
}

#[tokio::test]
async fn lift() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"active":false,"created_at":"2024-03-15T10:30:45.123+02:00","evidence":{"rule":"looping_agent","count":123456789,"fingerprint":"sample","threshold":-123456789,"window_end":"2024-03-15T10:30:45.123+02:00","window_start":"2023-12-31T23:59:59.999-05:30"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","rule":"looping_agent","service_account_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .agent_verdicts()
        .lift(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::LiftAgentVerdictBody>(r#"{"reason":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts/3fa85f64-5717-4562-b3fc-2c963f66afa6/lift"]);
}
