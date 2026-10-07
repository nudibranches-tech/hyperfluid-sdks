// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_alerting_bindings() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"channel_ids":["00000000-0000-0000-0000-000000000000"],"signal":"sample"}]"#,
    );
    client
        .alerting_settings()
        .list_organization_alerting_bindings(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings"]
    );
}

#[tokio::test]
async fn update_organization_alerting_binding() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .alerting_settings()
        .update_organization_alerting_binding(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "signal",
            decode::<hyperfluid::models::SetBindingsBody>(
                r#"{"channel_ids":["00000000-0000-0000-0000-000000000000"]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings/signal"]);
}

#[tokio::test]
async fn list_organization_alerting_channels() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .alerting_settings()
        .list_organization_alerting_channels(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels"]
    );
}

#[tokio::test]
async fn create_organization_alerting_channel() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .alerting_settings()
        .create_organization_alerting_channel(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ChannelBody>(r#"{"kind":"email","name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels"]
    );
}

#[tokio::test]
async fn update_organization_alerting_channel() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .alerting_settings()
        .update_organization_alerting_channel(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ChannelBody>(r#"{"kind":"email","name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_alerting_channel() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .alerting_settings()
        .delete_organization_alerting_channel(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn test_organization_alerting_channel() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .alerting_settings()
        .test_organization_alerting_channel(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6/test"]);
}

#[tokio::test]
async fn list_organization_alerting_events() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"fired_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resource_id":"sample","resource_name":"sample","severity":"sample","signal":"sample","status":"sample","value_pct":0.1}]"#,
    );
    client
        .alerting_settings()
        .list_organization_alerting_events(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/events"]
    );
}

#[tokio::test]
async fn list_organization_alerting_thresholds() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}]"#,
    );
    client
        .alerting_settings()
        .list_organization_alerting_thresholds(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds"]
    );
}

#[tokio::test]
async fn update_organization_alerting_threshold() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}"#,
    );
    client
        .alerting_settings()
        .update_organization_alerting_threshold(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "signal",
            decode::<hyperfluid::models::SetThresholdsBody>(
                r#"{"critical_pct":-2147483648,"warning_pct":123456789}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"]);
}

#[tokio::test]
async fn delete_organization_alerting_threshold() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}"#,
    );
    client
        .alerting_settings()
        .delete_organization_alerting_threshold(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "signal",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"]);
}
