// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"open_records":[{"argo_instance":"sample","at":"2024-03-15T10:30:45.123+02:00","by_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"pause"}],"project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"token_last4":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","url":"sample"}"#,
    );
    client
        .argo_cd()
        .connection()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"open_records":[{"argo_instance":"sample","at":"2024-03-15T10:30:45.123+02:00","by_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"pause"}],"project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"token_last4":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","url":"sample"}"#,
    );
    client
        .argo_cd()
        .connection()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PutArgocdConnectionRequest>(
                r#"{"project":"sample","url":"sample"}"#,
            ),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .argo_cd()
        .connection()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"]
    );
}

#[tokio::test]
async fn test() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ok":false,"project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"visible_applications":-123456789}"#,
    );
    client
        .argo_cd()
        .connection()
        .test(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::TestArgocdConnectionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection/test"]);
}
