// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","version_no":123456789,"widget_count":-9007199254740993}]"#,
    );
    client
        .dashboards()
        .versions()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions"]);
}

#[tokio::test]
async fn restore() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}"#,
    );
    client
        .dashboards()
        .versions()
        .restore(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            1,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions/1/restore"]);
}
