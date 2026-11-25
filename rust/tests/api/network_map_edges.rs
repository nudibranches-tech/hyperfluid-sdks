// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn cut() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"edge_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
    );
    client
        .network_map()
        .edges()
        .cut(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::EdgeActionBody>(r#"{"reason":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/cut"]);
}

#[tokio::test]
async fn restore() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"edge_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
    );
    client
        .network_map()
        .edges()
        .restore(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::EdgeActionBody>(r#"{"reason":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore"]);
}
