// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"waiting_for_session","steps_total":123456789,"subject":{"id":"sample","kind":"sample","name":"sample"}}]"#,
    );
    client
        .log_investigations()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","elapsed_ms":9007199254740993,"events":[{"kind":"run_status","elapsed_ms":9007199254740993,"status":"paused","step":-2147483648,"steps_max":-123456789,"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","lines":[{"message":"sample","ts":"2024-03-15T10:30:45.123+02:00"}],"masked":{"by_kind":{"alpha":2147483647},"total":2147483647},"model":"sample","status":"finished","step":-123456789,"steps_max":-2147483648,"subject":{"id":"sample","kind":"sample","name":"sample"},"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789,"view":{"end":"2023-12-31T23:59:59.999-05:30","start":"2023-12-31T23:59:59.999-05:30"}}"#,
    );
    client.log_investigations().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateLogInvestigationRequest>(r#"{"lines":[{"message":"sample","ts":"2023-12-31T23:59:59.999-05:30"}],"subject":{"kind":"container_app","id":"00000000-0000-0000-0000-000000000000"},"view":{"end":"2024-03-15T10:30:45.123+02:00","start":"2023-12-31T23:59:59.999-05:30"}}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"]
    );
}

#[tokio::test]
async fn delete_all() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"deleted":-9007199254740993}"#,
    );
    client
        .log_investigations()
        .delete_all(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","elapsed_ms":9007199254740993,"events":[{"kind":"run_status","elapsed_ms":9007199254740993,"status":"paused","step":-2147483648,"steps_max":-123456789,"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","lines":[{"message":"sample","ts":"2024-03-15T10:30:45.123+02:00"}],"masked":{"by_kind":{"alpha":2147483647},"total":2147483647},"model":"sample","status":"finished","step":-123456789,"steps_max":-2147483648,"subject":{"id":"sample","kind":"sample","name":"sample"},"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789,"view":{"end":"2023-12-31T23:59:59.999-05:30","start":"2023-12-31T23:59:59.999-05:30"}}"#,
    );
    client
        .log_investigations()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .log_investigations()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn credential() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .log_investigations()
        .credential(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/credential"]);
}

#[tokio::test]
async fn list_events() {
    let (client, requests) = mock(200, Some("text/event-stream"), "data: {\"kind\":\"run_status\",\"elapsed_ms\":-9007199254740993,\"status\":\"finished\",\"step\":2147483647,\"steps_max\":-123456789,\"tokens_max\":9007199254740993,\"tokens_used\":-9007199254740993,\"turn\":2147483647}\n\n");
    let mut stream = client
        .log_investigations()
        .list_events(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    while let Some(event) = stream.next().await {
        event.unwrap();
    }
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"]);
}

#[tokio::test]
async fn feedback() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .log_investigations()
        .feedback(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::LogInvestigationFeedbackRequest>(r#"{"useful":false}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/feedback"]);
}

#[tokio::test]
async fn create_follow_up() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .log_investigations()
        .create_follow_up(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::FollowUpLogInvestigationRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/follow-ups"]);
}

#[tokio::test]
async fn steer() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .log_investigations()
        .steer(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SteerLogInvestigationRequest>(r#"{"message":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/steer"]);
}

#[tokio::test]
async fn stop() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .log_investigations()
        .stop(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop"]);
}
