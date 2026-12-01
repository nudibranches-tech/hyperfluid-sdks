// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"choice_allowed":false,"items":[{"id":"sample","is_default":false,"machine_count":2147483647,"shared_pool":false,"zone_count":-123456789}],"spread":"Required"}"#,
    );
    client
        .placement_groups()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups"]
    );
}
