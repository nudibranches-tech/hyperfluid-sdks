// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_organization_users() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","first_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_name":"sample","roles":[{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":true,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2023-12-31T23:59:59.999-05:30"}]}]"#,
    );
    client
        .super_organizations_list_users()
        .list_organization_users("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"]
    );
}
