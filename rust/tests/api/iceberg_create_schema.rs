// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_data_container_iceberg_schema() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cdc_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_container_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","location":"sample","medallion_tier":"sample","schema_name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .iceberg_create_schema()
        .create_data_container_iceberg_schema(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateMedallionSchemaRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas"]
    );
}
