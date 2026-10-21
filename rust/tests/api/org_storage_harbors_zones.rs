// this file is @generated
use crate::mock;

#[tokio::test]
async fn enable_storage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}"#,
    );
    client
        .org_storage()
        .harbors()
        .zones()
        .enable_storage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "harbor_slug",
            "zone_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id"]);
}

#[tokio::test]
async fn disable_storage() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .org_storage()
        .harbors()
        .zones()
        .disable_storage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "harbor_slug",
            "zone_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id"]);
}
