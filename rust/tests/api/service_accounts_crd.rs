// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"iam_sa_client_id":"sample","iam_sa_credentials_path":"sample","iam_sa_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","public_client":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .service_accounts()
        .crd()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateServiceAccountCrdRequestBody>(
                r#"{"client_id":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}"#,
    );
    client
        .service_accounts()
        .crd()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "client_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}"#,
    );
    client.service_accounts().crd().update("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "client_id", decode::<hyperfluid::models::UpdateServiceAccountCrdRequestBody>(r#"{"enabled":true,"public_client":false,"redirect_uris":["sample"],"web_origins":["sample"]}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .service_accounts()
        .crd()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "client_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"]);
}

#[tokio::test]
async fn rotate_secret() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}"#,
    );
    client
        .service_accounts()
        .crd()
        .rotate_secret(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "client_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id/rotate-secret"]);
}
