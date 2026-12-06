// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"changes":[{"actor_unknown":true,"change":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","untrusted_text":{}}],"unacknowledged":-2147483648}"#,
    );
    client
        .access_requests()
        .access()
        .direct_changes()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes"]
    );
}

#[tokio::test]
async fn acknowledge() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"actor_unknown":false,"change":"sample","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","untrusted_text":{}}"#,
    );
    client
        .access_requests()
        .access()
        .direct_changes()
        .acknowledge(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AcknowledgeDirectAccessChangeBody>(r#"{"note":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/acknowledge"]);
}
