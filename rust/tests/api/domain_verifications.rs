// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_domains() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}]"#,
    );
    client
        .domain_verifications()
        .list_organization_domains("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains"]
    );
}

#[tokio::test]
async fn create_organization_domain() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}"#,
    );
    client
        .domain_verifications()
        .create_organization_domain(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateDomainVerificationRequestBody>(
                r#"{"apex":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains"]
    );
}

#[tokio::test]
async fn retrieve_organization_domain() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}"#,
    );
    client
        .domain_verifications()
        .retrieve_organization_domain(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_domain() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .domain_verifications()
        .delete_organization_domain(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn rotate_token_organization_domain() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}"#,
    );
    client
        .domain_verifications()
        .rotate_token_organization_domain(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/rotate-token"]);
}

#[tokio::test]
async fn verify_now_organization_domain() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}"#,
    );
    client
        .domain_verifications()
        .verify_now_organization_domain(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify-now"]);
}
