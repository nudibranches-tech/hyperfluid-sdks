// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_unsubscribe() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client
        .newsletter()
        .retrieve_unsubscribe("token")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/newsletter/unsubscribe/token"]
    );
}

#[tokio::test]
async fn update_unsubscribe() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client
        .newsletter()
        .update_unsubscribe("token")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/newsletter/unsubscribe/token"]
    );
}
