// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_context_provider() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .security_api()
        .retrieve_context_provider("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update_context_provider() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .security_api()
        .update_context_provider(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateContextProviderBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete_context_provider() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .security_api()
        .delete_context_provider("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn sync_context_provider() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .security_api()
        .sync_context_provider("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6/sync"]
    );
}

#[tokio::test]
async fn retrieve_contextual_restriction() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#,
    );
    client
        .security_api()
        .retrieve_contextual_restriction("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update_contextual_restriction() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#,
    );
    client
        .security_api()
        .update_contextual_restriction(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateContextualRestrictionBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete_contextual_restriction() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .security_api()
        .delete_contextual_restriction("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn get_data_dock_security_settings_handler() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .security_api()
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
        r#"{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .security_api()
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
async fn list_org_context_providers() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"providers":[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .security_api()
        .list_org_context_providers("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers"]
    );
}

#[tokio::test]
async fn create_org_context_provider() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.security_api().create_org_context_provider("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateContextProviderBody>(r#"{"config":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"name":"sample","provider_type":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers"]
    );
}

#[tokio::test]
async fn list_org_contextual_restrictions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"restrictions":[{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","priority":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}]}"#,
    );
    client
        .security_api()
        .list_org_contextual_restrictions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions"]
    );
}

#[tokio::test]
async fn create_org_contextual_restriction() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#,
    );
    client.security_api().create_org_contextual_restriction("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateContextualRestrictionBody>(r#"{"data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"name":"sample","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#), None).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions"]
    );
}

#[tokio::test]
async fn retrieve_effective() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"column_label_matching":false,"contextual_restrictions_enabled":true,"office_hours_enabled":false,"read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"zero_trust_mode":false}"#,
    );
    client
        .security_api()
        .retrieve_effective(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/effective"]);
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

#[tokio::test]
async fn retrieve_org_user_context() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attribute_sources":{"alpha":"sample"},"attributes":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"user_id":"sample"}"#,
    );
    client
        .security_api()
        .retrieve_org_user_context(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "user_id",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/user_id/context"]
    );
}
