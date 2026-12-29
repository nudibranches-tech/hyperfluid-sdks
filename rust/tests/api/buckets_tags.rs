// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn update() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"managed":true}"#);
    client
        .buckets()
        .tags()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            decode::<hyperfluid::models::SetBucketTagsRequest>(
                r#"{"tags":[{"key":"sample","value":"sample"}]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .buckets()
        .tags()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags"]
    );
}
