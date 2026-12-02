// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn apply() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"results":[{"index":-9007199254740993,"outcome":"refused"}]}"#,
    );
    client
        .manifests()
        .apply(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ApplyManifestsRequest>(r#"{"documents":"sample"}"#),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/manifests/apply"]);
}
