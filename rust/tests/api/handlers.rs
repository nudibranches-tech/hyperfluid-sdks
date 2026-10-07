// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn delete_data_container() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .handlers()
        .delete_data_container("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn create_organization_user() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","first_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_name":"sample"}"#,
    );
    client
        .handlers()
        .create_organization_user(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AddUser>(r#"{"email":"alice@example.com"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"]
    );
}

#[tokio::test]
async fn delete_organization_user() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .handlers()
        .delete_organization_user(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn create_user() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","first_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_name":"sample"}"#,
    );
    client.handlers().create_user(decode::<hyperfluid::models::CreateUser>(r#"{"email":"alice@example.com","first_name":"sample","last_name":"sample","oauth_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/users"]);
}
