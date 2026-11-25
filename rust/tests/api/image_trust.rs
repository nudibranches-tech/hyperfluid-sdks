// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_digest() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"signatures":[{"digest":"sample","signed":false,"signers":["sample"]}]}"#,
    );
    client
        .image_trust()
        .create_digest(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DigestSignaturesRequest>(r#"{"digests":["sample"]}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-trust/digests"]
    );
}
