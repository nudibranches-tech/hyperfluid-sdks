// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_data_docks() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}]"#,
    );
    client
        .harbors()
        .list_data_docks(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks"]
    );
}

#[tokio::test]
async fn enable_sql_engine() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data_dock_slug":"sample"}"#,
    );
    client
        .harbors()
        .enable_sql_engine(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::EnableSqlEngineRequest>(
                r#"{"name":"sample","slug":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql-engine/enable"]
    );
}

#[tokio::test]
async fn list_organization_environments_directory() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"name":"sample","slug":"sample"}]"#,
    );
    client
        .harbors()
        .list_organization_environments_directory(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/directory"]
    );
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"00000000-0000-0000-0000-000000000000","name":"sample","namespace":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample"}]"#,
    );
    client
        .harbors()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors"]
    );
}

#[tokio::test]
async fn retrieve_governance() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"discoverable":true}"#);
    client
        .harbors()
        .retrieve_governance(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance"]);
}

#[tokio::test]
async fn update_governance() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"discoverable":true}"#);
    client
        .harbors()
        .update_governance(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::EnvironmentGovernance>(r#"{"discoverable":true}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance"]);
}

#[tokio::test]
async fn retrieve_network_isolation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"network_isolation":"strict"}"#,
    );
    client
        .harbors()
        .retrieve_network_isolation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation"]);
}

#[tokio::test]
async fn update_network_isolation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"network_isolation":"strict"}"#,
    );
    client
        .harbors()
        .update_network_isolation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetHarborNetworkIsolationRequest>(
                r#"{"network_isolation":"strict"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation"]);
}
