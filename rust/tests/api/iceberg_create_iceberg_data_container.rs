// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_iceberg_data_container() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample"}"#,
    );
    client.iceberg_create_iceberg_data_container().create_iceberg_data_container(decode::<hyperfluid::models::CreateIcebergDataContainerRequestBody>(r#"{"data_dock_id":"00000000-0000-0000-0000-000000000000","name":"sample","s3_bucket":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-containers/iceberg"]
    );
}
