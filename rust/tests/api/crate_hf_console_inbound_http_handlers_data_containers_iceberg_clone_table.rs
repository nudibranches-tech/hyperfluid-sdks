// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn tables_clone_data_container_iceberg() {
    let (client, requests) = mock(204, None, r#""#);
    client.crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table().tables_clone_data_container_iceberg("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CloneIcebergTableRequestBody>(r#"{"source_schema_name":"sample","source_table_name":"sample","target_schema_name":"sample","target_table_name":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/clone"]);
}
