// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_organization_sapience_gpu_resources() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"nodes":[{"allocatable":-123456789,"allocated":-2147483648,"capacity":2147483647,"consumers":[{"gpu_count":123456789,"redacted":true}],"free":-2147483648,"gpu_resource_key":"sample","node_name":"sample","schedulable":false,"taints":["sample"]}],"summary":{"allocated":-123456789,"free":-123456789,"node_count":-123456789,"product_models":["sample"],"schedulable_count":2147483647,"total":123456789}}"#,
    );
    client
        .sapience_resources()
        .list_organization_sapience_gpu_resources(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/gpu-resources"]
    );
}
