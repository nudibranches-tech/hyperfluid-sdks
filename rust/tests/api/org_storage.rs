// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_organization_storage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":-123456789,"storage_quota_gb":-2147483648}"#,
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
        r#"{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":-123456789,"storage_quota_gb":-2147483648}"#,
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
