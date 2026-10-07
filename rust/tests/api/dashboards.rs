// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","status":"draft","updated_at":"2023-12-31T23:59:59.999-05:30","widget_count":9007199254740993}]"#,
    );
    client
        .dashboards()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}"#,
    );
    client
        .dashboards()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateDashboardRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards"]
    );
}

#[tokio::test]
async fn copilot() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"model":"sample","widgets":[{"chart":{"chart_type":"table"},"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample","title":"sample"}]}"#,
    );
    client
        .dashboards()
        .copilot(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CopilotGenerateRequest>(
                r#"{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/copilot"]
    );
}

#[tokio::test]
async fn list_trash() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","status":"draft","updated_at":"2023-12-31T23:59:59.999-05:30","widget_count":9007199254740993}]"#,
    );
    client
        .dashboards()
        .list_trash("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/trash"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}"#,
    );
    client
        .dashboards()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}"#,
    );
    client
        .dashboards()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateDashboardRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dashboards()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn duplicate() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}"#,
    );
    client
        .dashboards()
        .duplicate(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DuplicateDashboardRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/duplicate"]);
}

#[tokio::test]
async fn check_health() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"ok":true,"title":"sample","widget_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]"#,
    );
    client
        .dashboards()
        .check_health(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/health"]);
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
        .restore(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore"]);
}

#[tokio::test]
async fn transfer() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}"#,
    );
    client
        .dashboards()
        .transfer(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::TransferDashboardRequest>(
                r#"{"new_owner_id":"00000000-0000-0000-0000-000000000000"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/transfer"]);
}

#[tokio::test]
async fn list_versions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","version_no":123456789,"widget_count":-9007199254740993}]"#,
    );
    client
        .dashboards()
        .list_versions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions"]);
}

#[tokio::test]
async fn restore_version() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}"#,
    );
    client
        .dashboards()
        .restore_version(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            1,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions/1/restore"]);
}
