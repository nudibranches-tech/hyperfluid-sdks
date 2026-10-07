// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_runner_flavors() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"custom_bounds":{"cpu_max":"sample","cpu_min":"sample","disk_max":"sample","disk_min":"sample","memory_max":"sample","memory_min":"sample"},"default_flavor":"c2","flavors":[{"flavor":"c2","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"}}]}"#,
    );
    client.ci_runners().list_runner_flavors().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/ci/runner-flavors"]);
}
