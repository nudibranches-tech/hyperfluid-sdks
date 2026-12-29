// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_services()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete_kafka_hf_service() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_services()
        .delete_kafka_hf_service("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_services()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateKafkaHfServiceRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn retrieve_cluster_ca() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"pem":"sample"}"#);
    client
        .kafka_services()
        .retrieve_cluster_ca("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/cluster-ca"]
    );
}

#[tokio::test]
async fn retrieve_metadata() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .kafka_services()
        .retrieve_metadata("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metadata"]
    );
}

#[tokio::test]
async fn node_pool_migration() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"phase":"sample"}"#);
    client
        .kafka_services()
        .node_pool_migration("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/node-pool-migration"]
    );
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"authorization":"grants","broker_replicas":2147483647,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":2147483647,"schema_registry_enabled":true,"slug":"sample","status":"sample","storage_size_gb":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .kafka_services()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_services()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateKafkaHfServiceRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services"]);
}

#[tokio::test]
async fn delete_kafka_hf_service_by_harbor() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_services()
        .delete_kafka_hf_service_by_harbor(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
