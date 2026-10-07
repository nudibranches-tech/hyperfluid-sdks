// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_data_container() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample"}"#,
    );
    client
        .get_data_container()
        .retrieve_data_container("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}
