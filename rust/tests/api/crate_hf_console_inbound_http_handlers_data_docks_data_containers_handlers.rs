// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_data_dock_data_containers() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample"}]"#,
    );
    client
        .crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers()
        .list_data_dock_data_containers(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-containers"]
    );
}
