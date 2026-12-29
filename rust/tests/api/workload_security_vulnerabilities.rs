// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn export_harbor_vulnerabilities() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"Trino","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"ComputeDock","namespace":"sample","workload":"sample","reason":"scan_pending"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}"#,
    );
    client
        .workload_security()
        .vulnerabilities()
        .export_harbor_vulnerabilities(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"]);
}

#[tokio::test]
async fn export_selected_vulnerabilities() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"Trino","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"ComputeDock","namespace":"sample","workload":"sample","reason":"scan_pending"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}"#,
    );
    client
        .workload_security()
        .vulnerabilities()
        .export_selected_vulnerabilities(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::VulnerabilityExportRequest>(
                r#"{"workloads":[{"kind":"AppInstance","name":"sample","namespace":"sample"}]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"]);
}

#[tokio::test]
async fn export_org_vulnerabilities() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"environments":["sample"],"exported_at":"2024-03-15T10:30:45.123+02:00","format":"sample","incomplete":[{"image":"sample","kind":"Trino","namespace":"sample","workload":"sample","reasons":["outdated"]}],"not_found":[{"kind":"ForgejoRunner","name":"sample","namespace":"sample"}],"not_scanned":[{"image":"sample","kind":"ComputeDock","namespace":"sample","workload":"sample","reason":"scan_pending"}],"organization":"sample","version":123456789,"vulnerabilities":[{"affected":[{"image":"sample","kind":"Kafka","namespace":"sample","workload":"sample","targets":["sample"]}],"cwe_ids":["sample"],"id":"sample","installed_version":"sample","kev":true,"key":"sample","pkg_name":"sample","severity":"sample"}]}"#,
    );
    client
        .workload_security()
        .vulnerabilities()
        .export_org_vulnerabilities(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"]);
}
