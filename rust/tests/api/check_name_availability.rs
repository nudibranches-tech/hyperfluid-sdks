// this file is @generated
use crate::mock;

#[tokio::test]
async fn check_harbor_name_available() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"available":false}"#);
    client
        .check_name_availability()
        .check_harbor_name_available(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/name/available"]
    );
}
