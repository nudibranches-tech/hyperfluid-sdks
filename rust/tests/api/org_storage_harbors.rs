// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}]"#,
    );
    client
        .org_storage()
        .harbors()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}"#,
    );
    client
        .org_storage()
        .harbors()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "harbor_slug",
            decode::<hyperfluid::models::PatchHarborStorageBindingRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug"]);
}
