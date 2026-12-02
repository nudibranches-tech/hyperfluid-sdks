// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}]"#,
    );
    client
        .helm_conversion()
        .runs()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}"#,
    );
    client.helm_conversion().runs().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::StartHelmConversionRunRequest>(r#"{"chart_path":"sample","engine":"claudeCode","repository_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}"#,
    );
    client
        .helm_conversion()
        .runs()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn cancel() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}"#,
    );
    client
        .helm_conversion()
        .runs()
        .cancel(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"]);
}

#[tokio::test]
async fn download() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    assert_eq!(
        &client
            .helm_conversion()
            .runs()
            .download(
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap()
            )
            .await
            .unwrap()
            .bytes()
            .await
            .unwrap()[..],
        r#"sample"#.as_bytes()
    );
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"]);
}

#[tokio::test]
async fn list_files() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"content":"sample","path":"sample","sha256":"sample"}]"#,
    );
    client
        .helm_conversion()
        .runs()
        .list_files(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/files"]);
}
