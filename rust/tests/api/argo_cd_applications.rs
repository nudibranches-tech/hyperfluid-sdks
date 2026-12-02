// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connection":{"host":"sample","project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"ui_base_url":"sample"},"counters":{"failing":-123456789,"out_of_sync":-123456789,"paused":-123456789,"synced":123456789,"total":2147483647},"items":[{"auto_sync":{"prune":false,"self_heal":true,"state":"manual"},"container_apps":[{"name":"sample"}],"health":"progressing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample"}]}"#,
    );
    client
        .argo_cd()
        .applications()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}"#,
    );
    client
        .argo_cd()
        .applications()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .argo_cd()
        .applications()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app"]);
}

#[tokio::test]
async fn retrieve_diff() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"changes":[{"path_segments":["sample"]}],"group":"sample","kind":"sample","name":"sample","namespace":"sample","secret":true,"truncated":false}],"truncated":true}"#,
    );
    client
        .argo_cd()
        .applications()
        .retrieve_diff(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/diff"]);
}

#[tokio::test]
async fn pause() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}"#,
    );
    client
        .argo_cd()
        .applications()
        .pause(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
            decode::<hyperfluid::models::ArgocdPauseRequest>(r#"{"reason":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/pause"]);
}

#[tokio::test]
async fn refresh() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .argo_cd()
        .applications()
        .refresh(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
            decode::<hyperfluid::models::ArgocdRefreshRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/refresh"]);
}

#[tokio::test]
async fn resume() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}"#,
    );
    client
        .argo_cd()
        .applications()
        .resume(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
            decode::<hyperfluid::models::ArgocdResumeRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/resume"]);
}

#[tokio::test]
async fn sync() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_sync":{"prune":false,"self_heal":false,"state":"paused"},"container_apps":[{"name":"sample"}],"health":"missing","instance":"sample","name":"sample","origin":{"kind":"standalone"},"source":{"kind":"helm","multi_source":false,"repo_url":"sample","target_revision":"sample"},"sync":"out_of_sync","ui_url":"sample","can_delete":false}"#,
    );
    client
        .argo_cd()
        .applications()
        .sync(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "app",
            decode::<hyperfluid::models::ArgocdSyncRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/sync"]);
}
