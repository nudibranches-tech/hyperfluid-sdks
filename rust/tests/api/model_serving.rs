// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}]"#,
    );
    client
        .model_serving()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}"#,
    );
    client.model_serving().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateModelServingRequest>(r#"{"display_name":"sample","model_id":"sample","model_type":"generation","runtime":"encoder"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings"]
    );
}

#[tokio::test]
async fn retrieve_gpu_availability() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budget":-9007199254740993,"budget_remaining":9007199254740993,"entitled":false,"fleet_allocatable":123456789,"fleet_free":-2147483648,"fleet_schedulable_allocatable":2147483647,"held":-9007199254740993,"max_grantable":123456789}"#,
    );
    client
        .model_serving()
        .retrieve_gpu_availability("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/gpu-availability"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}"#,
    );
    client
        .model_serving()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .model_serving()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}"#,
    );
    client
        .model_serving()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::PatchModelServingRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"]
    );
}
