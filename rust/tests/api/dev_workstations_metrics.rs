// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_dev_workstation_metrics() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .dev_workstations_metrics()
        .list_dev_workstation_metrics("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]
    );
}
