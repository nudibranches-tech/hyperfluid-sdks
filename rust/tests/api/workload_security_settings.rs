// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_hours":-2147483648,"platform_effective_hours":-2147483648}"#,
    );
    client
        .workload_security()
        .settings()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/settings"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_hours":-2147483648,"platform_effective_hours":-2147483648}"#,
    );
    client
        .workload_security()
        .settings()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetOrgSettingsBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/settings"]);
}
