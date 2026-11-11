// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"providers":[{"alias":"sample","display_name":"sample","enabled":true,"kind":"saml","managed_by_platform":true,"suspended_by_platform":false}],"sign_in_enforced_by_platform":true}"#,
    );
    client
        .identity_providers()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"alias":"sample","display_name":"sample","enabled":true,"kind":"saml","managed_by_platform":true,"suspended_by_platform":false}"#,
    );
    client
        .identity_providers()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateIdentityProviderRequest>(
                r#"{"alias":"sample","display_name":"sample","kind":"oidc"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers"]
    );
}

#[tokio::test]
async fn saml_metadata() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"signing_certificates":["sample"]}"#,
    );
    client
        .identity_providers()
        .saml_metadata(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ImportSamlMetadataRequest>(r#"{"metadata_xml":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/saml-metadata"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"alias":"sample","display_name":"sample","enabled":true,"kind":"saml","managed_by_platform":true,"suspended_by_platform":false}"#,
    );
    client
        .identity_providers()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "alias",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"alias":"sample","display_name":"sample","enabled":true,"kind":"saml","managed_by_platform":true,"suspended_by_platform":false}"#,
    );
    client
        .identity_providers()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "alias",
            decode::<hyperfluid::models::UpdateIdentityProviderRequest>(
                r#"{"display_name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .identity_providers()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "alias",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"]);
}
