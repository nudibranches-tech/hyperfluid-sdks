// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_tickets() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .support()
        .list_tickets(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets"]
    );
}

#[tokio::test]
async fn create_ticket() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .support()
        .create_ticket(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateSupportTicketRequest>(
                r#"{"body_markdown":"sample","subject":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets"]
    );
}

#[tokio::test]
async fn retrieve_ticket() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .support()
        .retrieve_ticket(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_ticket_events() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"actor_display":"sample","actor_kind":"org_user","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kind":"sample"}]"#,
    );
    client
        .support()
        .list_ticket_events(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"]);
}

#[tokio::test]
async fn list_ticket_messages() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]"#,
    );
    client
        .support()
        .list_ticket_messages(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages"]);
}

#[tokio::test]
async fn create_ticket_message() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
    );
    client
        .support()
        .create_ticket_message(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateSupportMessageRequest>(
                r#"{"body_markdown":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages"]);
}

#[tokio::test]
async fn status_ticket() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .support()
        .status_ticket(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateTicketStatusRequest>(r#"{"status":"open"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/status"]);
}
