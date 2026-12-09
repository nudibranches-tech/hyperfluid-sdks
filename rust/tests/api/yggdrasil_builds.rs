// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"build":{"commit_sha":"sample","covered_shas":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","digests":{"alpha":"sample"},"id":"00000000-0000-0000-0000-000000000000","product_id":"00000000-0000-0000-0000-000000000000","status":"waiting","tests":[{"name":"sample","state":"passed"}]},"issues":["sample"],"items":[{"id":"sample","key":"sample","kind":"entity","title":"sample"}],"log_sections":[{"line":2147483647,"lines":-123456789,"step":"image"}]}"#,
    );
    client
        .yggdrasil()
        .builds()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn capture() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"findings":-2147483648,"mode":"screens","not_captured":-2147483648,"renders":2147483647,"requested_at":"2024-03-15T10:30:45.123+02:00","screens":-2147483648,"status":"failed"}"#,
    );
    client
        .yggdrasil()
        .builds()
        .capture(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/capture"]);
}

#[tokio::test]
async fn retrieve_log() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"build_id":"00000000-0000-0000-0000-000000000000","from":123456789,"lines":["sample"],"sections":[{"line":-2147483648,"lines":-2147483648,"step":"image"}],"to":-2147483648,"total":2147483647}"#,
    );
    client
        .yggdrasil()
        .builds()
        .retrieve_log(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/log"]);
}

#[tokio::test]
async fn retrieve_render() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    assert_eq!(
        &client
            .yggdrasil()
            .builds()
            .retrieve_render(
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                "screen",
                "state",
                "file",
                None
            )
            .await
            .unwrap()
            .bytes()
            .await
            .unwrap()[..],
        r#"sample"#.as_bytes()
    );
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/renders/screen/state/file"]);
}
