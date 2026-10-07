// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_organization_storage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}"#,
    );
    client
        .org_storage()
        .retrieve_organization_storage("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage"]
    );
}

#[tokio::test]
async fn update_organization_storage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}"#,
    );
    client
        .org_storage()
        .update_organization_storage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PatchOrgStorageRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage"]
    );
}

#[tokio::test]
async fn list_organization_storage_harbors() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}]"#,
    );
    client
        .org_storage()
        .list_organization_storage_harbors("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors"]
    );
}

#[tokio::test]
async fn update_organization_storage_harbor() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}"#,
    );
    client
        .org_storage()
        .update_organization_storage_harbor(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "harbor_slug",
            decode::<hyperfluid::models::PatchHarborStorageBindingRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug"]);
}

#[tokio::test]
async fn list_organization_storage_zones() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"enabled":true,"name":"sample","primary":false,"ready":true,"s3_gateway_enabled":false,"zone_id":"sample"}]"#,
    );
    client
        .org_storage()
        .list_organization_storage_zones("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones"]
    );
}

#[tokio::test]
async fn enable_zone() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}"#,
    );
    client
        .org_storage()
        .enable_zone(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "zone_id",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones/zone_id"]
    );
}
