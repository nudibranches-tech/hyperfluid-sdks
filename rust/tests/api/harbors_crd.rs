// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"id":"00000000-0000-0000-0000-000000000000","name":"sample","namespace":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample"}"#,
    );
    client
        .harbors()
        .crd()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateHarborCrdRequestBody>(
                r#"{"name":"sample","slug":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .harbors()
        .crd()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "harbor_slug",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd/harbor_slug"]);
}
