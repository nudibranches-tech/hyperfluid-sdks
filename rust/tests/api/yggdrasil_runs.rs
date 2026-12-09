// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attempt":-2147483648,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":true,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-2147483648,"status":"taken_over","steps":[{"state":"todo","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":9007199254740993}"#,
    );
    client
        .yggdrasil()
        .runs()
        .retry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::RetryRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"]);
}

#[tokio::test]
async fn stop() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attempt":-2147483648,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":true,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-2147483648,"status":"taken_over","steps":[{"state":"todo","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":9007199254740993}"#,
    );
    client
        .yggdrasil()
        .runs()
        .stop(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop"]);
}

#[tokio::test]
async fn retrieve_timeline() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","run_id":"00000000-0000-0000-0000-000000000000","stages":[{"at":"2024-03-15T10:30:45.123+02:00","status":"queued"}],"status":"starting","usage":{"tokens_in":9007199254740993,"tokens_out":9007199254740993}}"#,
    );
    client
        .yggdrasil()
        .runs()
        .retrieve_timeline(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/timeline"]);
}

#[tokio::test]
async fn retrieve_transcript() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bytes":-2147483648,"complete":true,"parts":[{"kind":"message","role":"prompt","text":"sample"}],"run_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .yggdrasil()
        .runs()
        .retrieve_transcript(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/transcript"]);
}
