// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_container_apps_usage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"apps":[{"app_id":"00000000-0000-0000-0000-000000000000","cpu_allocation_millicores":-2147483648,"cpu_millicores":[{"ts":-9007199254740993}],"instances":[{"name":"sample","restarts":-9007199254740993}],"memory_limit_mib":-2147483648,"memory_mib":[{"ts":9007199254740993}],"restarts":9007199254740993}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","range":"sample"}"#,
    );
    client
        .monitoring()
        .harbors()
        .retrieve_container_apps_usage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/usage"]);
}

#[tokio::test]
async fn retrieve_virtual_machines_usage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"harbor_id":"00000000-0000-0000-0000-000000000000","range":"sample","virtual_machines":[{"cpu_millicores":[{"ts":9007199254740993}],"memory_mib":[{"ts":-9007199254740993}],"name":"sample"}]}"#,
    );
    client
        .monitoring()
        .harbors()
        .retrieve_virtual_machines_usage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/usage"]);
}

#[tokio::test]
async fn retrieve_volumes_usage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"harbor_id":"00000000-0000-0000-0000-000000000000","volumes":[{"name":"sample"}]}"#,
    );
    client
        .monitoring()
        .harbors()
        .retrieve_volumes_usage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/usage"]);
}
