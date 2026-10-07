// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_airflow_connections() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}]"#,
    );
    client
        .airflow_connections()
        .list_organization_airflow_connections(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections"]);
}

#[tokio::test]
async fn create_organization_airflow_connection() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}"#,
    );
    client
        .airflow_connections()
        .create_organization_airflow_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateAirflowConnectionRequest>(r#"{"conn_id":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections"]);
}

#[tokio::test]
async fn retrieve_organization_airflow_connection() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}"#,
    );
    client
        .airflow_connections()
        .retrieve_organization_airflow_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "connection_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"]);
}

#[tokio::test]
async fn delete_organization_airflow_connection() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .airflow_connections()
        .delete_organization_airflow_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "connection_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"]);
}

#[tokio::test]
async fn update_organization_airflow_connection() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .airflow_connections()
        .update_organization_airflow_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "connection_name",
            decode::<hyperfluid::models::PatchAirflowConnectionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"]);
}

#[tokio::test]
async fn create_s3_session() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access_key_id":"sample","endpoint":"sample","region":"sample","secret_access_key":"sample","session_token":"sample"}"#,
    );
    client
        .airflow_connections()
        .create_s3_session(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "connection_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name/s3-session"]);
}
