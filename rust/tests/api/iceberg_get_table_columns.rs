// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_data_container_iceberg_schema_table_columns() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"data_type":"sample","name":"sample","nullable":true}]"#,
    );
    client
        .iceberg_get_table_columns()
        .list_data_container_iceberg_schema_table_columns(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "schema_name",
            "table_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/schema_name/tables/table_name/columns"]);
}
