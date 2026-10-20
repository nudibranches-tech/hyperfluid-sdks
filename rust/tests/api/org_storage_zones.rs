// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"driver":"cephRgw","enabled":false,"grant_primary":true,"granted":false,"name":"sample","primary":false,"ready":true,"s3_gateway_enabled":false,"zone_id":"sample"}]"#,
    );
    client
        .org_storage()
        .zones()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones"]
    );
}

#[tokio::test]
async fn enable() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":-123456789,"storage_quota_gb":-2147483648}"#,
    );
    client
        .org_storage()
        .zones()
        .enable(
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
