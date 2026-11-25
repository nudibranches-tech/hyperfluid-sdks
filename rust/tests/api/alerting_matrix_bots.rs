// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_alerting_matrix_bots() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}]"#,
    );
    client
        .alerting_matrix_bots()
        .list_organization_alerting_matrix_bots(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots"]
    );
}

#[tokio::test]
async fn create_organization_alerting_matrix_bot() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}"#,
    );
    client.alerting_matrix_bots().create_organization_alerting_matrix_bot("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::MatrixBotBody>(r#"{"name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","user_id":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots"]
    );
}

#[tokio::test]
async fn retrieve_organization_alerting_matrix_bot() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}"#,
    );
    client
        .alerting_matrix_bots()
        .retrieve_organization_alerting_matrix_bot(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_organization_alerting_matrix_bot() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}"#,
    );
    client.alerting_matrix_bots().update_organization_alerting_matrix_bot("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::MatrixBotBody>(r#"{"name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","user_id":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_alerting_matrix_bot() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .alerting_matrix_bots()
        .delete_organization_alerting_matrix_bot(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn relogin_organization_alerting_matrix_bot() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}"#,
    );
    client
        .alerting_matrix_bots()
        .relogin_organization_alerting_matrix_bot(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6/relogin"]);
}
