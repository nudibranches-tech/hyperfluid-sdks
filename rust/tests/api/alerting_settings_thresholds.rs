// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}]"#,
    );
    client
        .alerting_settings()
        .thresholds()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}"#,
    );
    client
        .alerting_settings()
        .thresholds()
        .update(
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
async fn delete() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}"#,
    );
    client
        .alerting_settings()
        .thresholds()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "signal",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"]);
}
