// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"subjects":[{"compatibility":"FULL","latest_version":-2147483648,"schema_type":"json","subject":"sample"}]}"#,
    );
    client
        .kafka_schemas()
        .schemas()
        .subjects()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects"]
    );
}

#[tokio::test]
async fn update_compatibility() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"level":"FORWARD","subject":"sample"}"#,
    );
    client
        .kafka_schemas()
        .schemas()
        .subjects()
        .update_compatibility(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "subject",
            decode::<hyperfluid::models::SetKafkaSchemaCompatibilityRequest>(
                r#"{"level":"FORWARD"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility"]);
}

#[tokio::test]
async fn check_kafka_compatibility() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"is_compatible":false,"messages":["sample"]}"#,
    );
    client
        .kafka_schemas()
        .schemas()
        .subjects()
        .check_kafka_compatibility(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "subject",
            decode::<hyperfluid::models::CheckKafkaSchemaCompatibilityRequest>(
                r#"{"schema":"sample","schema_type":"protobuf"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility-check"]);
}

#[tokio::test]
async fn list_versions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"versions":[-2147483648]}"#,
    );
    client
        .kafka_schemas()
        .schemas()
        .subjects()
        .list_versions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "subject",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions"]);
}

#[tokio::test]
async fn create_version() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"id":-2147483648}"#);
    client
        .kafka_schemas()
        .schemas()
        .subjects()
        .create_version(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "subject",
            decode::<hyperfluid::models::RegisterKafkaSchemaRequest>(
                r#"{"schema":"sample","schema_type":"protobuf"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions"]);
}

#[tokio::test]
async fn retrieve_version() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"id":-2147483648,"references":[{"name":"sample","subject":"sample","version":-123456789}],"schema":"sample","schema_type":"protobuf","subject":"sample","version":2147483647}"#,
    );
    client
        .kafka_schemas()
        .schemas()
        .subjects()
        .retrieve_version(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "subject",
            "version",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions/version"]);
}
