// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}"#,
    );
    client
        .argo_cd()
        .applications()
        .revisions()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
            decode::<hyperfluid::models::ArgocdChangeRevisionRequest>(r#"{"revision":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revision"]);
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branches":["sample"],"current":"sample","kind":"helm","listable":true,"tags":["sample"],"versions":["sample"]}"#,
    );
    client
        .argo_cd()
        .applications()
        .revisions()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revisions"]);
}
