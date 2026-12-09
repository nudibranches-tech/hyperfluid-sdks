// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_answer() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"answer":"sample"}"#);
    client
        .yggdrasil()
        .assist()
        .create_answer(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DraftQuestionRequest>(
                r#"{"question":"sample","sentence":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/answers"]);
}

#[tokio::test]
async fn create_draft() {
    let (client, requests) = mock(200, Some("text/event-stream"), "data: {\"type\":\"capability\",\"purpose\":\"sample\",\"slug\":\"sample\",\"title\":\"sample\"}\n\n");
    let mut stream = client
        .yggdrasil()
        .assist()
        .create_draft(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DraftRequest>(r#"{"sentence":"sample"}"#),
        )
        .await
        .unwrap();
    while let Some(event) = stream.next().await {
        event.unwrap();
    }
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/drafts"]);
}
