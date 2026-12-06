// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_sponsor() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"removed_grants":-2147483648}"#,
    );
    client
        .service_accounts()
        .retrieve_sponsor(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/sponsor"]);
}

#[tokio::test]
async fn update_sponsor() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"removed_grants":-2147483648}"#,
    );
    client
        .service_accounts()
        .update_sponsor(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetServiceAccountSponsorRequest>(
                r#"{"user_id":"00000000-0000-0000-0000-000000000000"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/sponsor"]);
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"service_accounts":[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"iam_sa_client_id":"sample","iam_sa_credentials_path":"sample","iam_sa_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","public_client":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .service_accounts()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts"]
    );
}

#[tokio::test]
async fn download() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_url":"sample","auth_uri":"sample","client_id":"sample","client_secret":"sample","issuer":"sample","org":"sample","org_id":"00000000-0000-0000-0000-000000000000","token_uri":"sample"}"#,
    );
    client
        .service_accounts()
        .download(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"]);
}
