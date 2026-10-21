// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"common_prefixes":["sample"],"is_truncated":false,"objects":[{"key":"sample","last_modified":"sample","size":9007199254740993}],"prefix":"sample"}"#,
    );
    client
        .buckets()
        .objects()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects"]
    );
}
