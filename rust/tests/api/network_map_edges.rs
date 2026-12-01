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

#[tokio::test]
async fn retrieve_traffic() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"available":false,"drop_reasons":[{"flows":-9007199254740993,"policy_denied":false,"reason":"sample"}],"drop_reasons_available":false,"dropped_per_sec":[{"at":"2023-12-31T23:59:59.999-05:30"}],"forwarded_per_sec":[{"at":"2023-12-31T23:59:59.999-05:30"}],"from":"2024-03-15T10:30:45.123+02:00","matched":false,"scope":"into_destination","step_secs":-9007199254740993,"to":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .network_map()
        .edges()
        .retrieve_traffic(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/traffic"]);
}
