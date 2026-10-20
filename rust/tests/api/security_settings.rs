// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn get_data_dock_security_settings_handler() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"00000000-0000-0000-0000-000000000000","read_only_mode":false,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":true,"table_label_matching":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .security_api()
        .settings()
        .get_data_dock_security_settings_handler(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"]
    );
}

#[tokio::test]
async fn update_data_dock_security_settings_handler() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"00000000-0000-0000-0000-000000000000","read_only_mode":false,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":true,"table_label_matching":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .security_api()
        .settings()
        .update_data_dock_security_settings_handler(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateDataDockSecuritySettingsBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"]
    );
}

#[tokio::test]
async fn get_org_security_settings_handler() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}"#,
    );
    client
        .security_api()
        .settings()
        .get_org_security_settings_handler("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"]
    );
}

#[tokio::test]
async fn update_org_security_settings_handler() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}"#,
    );
    client
        .security_api()
        .settings()
        .update_org_security_settings_handler(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateOrgSecuritySettingsBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"]
    );
}
