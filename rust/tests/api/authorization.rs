// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn check_access() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"ontology:delete","allowed":true,"resource_id":"sample"}]"#,
    );
    client
        .authorization()
        .check_access(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AccessCheckRequestBody>(
                r#"{"checks":[{"action":"managed_postgresql_backup:delete"}]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/check"]
    );
}

#[tokio::test]
async fn delete_organization_grant() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_organization_grant(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_organization_groups() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}]"#,
    );
    client
        .authorization()
        .list_organization_groups("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"]
    );
}

#[tokio::test]
async fn create_organization_group() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .authorization()
        .create_organization_group(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateGroupRequestBody>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"]
    );
}

#[tokio::test]
async fn retrieve_organization_group() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .authorization()
        .retrieve_organization_group(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_organization_group() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .authorization()
        .update_organization_group(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateGroupRequestBody>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_group() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_organization_group(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_organization_group_grants() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]"#,
    );
    client
        .authorization()
        .list_organization_group_grants(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"]);
}

#[tokio::test]
async fn create_organization_group_grant() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}"#,
    );
    client
        .authorization()
        .create_organization_group_grant(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateGrantRequestBody>(
                r#"{"permission_id":"00000000-0000-0000-0000-000000000000"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"]);
}

#[tokio::test]
async fn list_organization_group_members() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"principal_id":"00000000-0000-0000-0000-000000000000","principal_name":"sample","principal_type":"sample"}]"#,
    );
    client
        .authorization()
        .list_organization_group_members(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members"]);
}

#[tokio::test]
async fn create_organization_group_member() {
    let (client, requests) = mock(204, None, r#""#);
    client.authorization().create_organization_group_member("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::AddGroupMemberRequestBody>(r#"{"principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members"]);
}

#[tokio::test]
async fn delete_organization_group_member() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_organization_group_member(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "principal_type",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_organization_group_role() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .update_organization_group_role(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_group_role() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_organization_group_role(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_organization_organization_policies() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requirements":[{"kind":"principal_attribute_equals","key":"sample","value":"sample"}],"resource_id":"sample","resource_type":"sample"}]"#,
    );
    client
        .authorization()
        .list_organization_organization_policies(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies"]
    );
}

#[tokio::test]
async fn create_organization_organization_policy() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"action":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requirements":[{"kind":"principal_attribute_equals","key":"sample","value":"sample"}],"resource_id":"sample","resource_type":"sample"}"#,
    );
    client
        .authorization()
        .create_organization_organization_policy(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateOrganizationPolicyRequestBody>(
                r#"{"action":"sample","resource_id":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies"]
    );
}

#[tokio::test]
async fn delete_organization_organization_policy() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_organization_organization_policy(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_organization_principal_groups() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}]"#,
    );
    client
        .authorization()
        .list_organization_principal_groups(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "principal_type",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"]);
}

#[tokio::test]
async fn list_organization_principal_resolved_access() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"conditional":false,"effect":"sample","permission_key":"sample"}]"#,
    );
    client
        .authorization()
        .list_organization_principal_resolved_access(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "principal_type",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/resolved-access"]);
}

#[tokio::test]
async fn preview_role_change() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"becomes_sensitive":false,"holders":{"groups":-123456789,"service_accounts":-123456789,"users":-123456789,"via_requests":123456789},"lose_elsewhere_held":-2147483648,"needs_request":true,"open_requests_reclassified":-2147483648}"#,
    );
    client
        .authorization()
        .preview_role_change(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/change-preview"]);
}

#[tokio::test]
async fn list_organization_service_account_grants() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]"#,
    );
    client
        .authorization()
        .list_organization_service_account_grants(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"]);
}

#[tokio::test]
async fn create_organization_service_account_grant() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}"#,
    );
    client
        .authorization()
        .create_organization_service_account_grant(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateGrantRequestBody>(
                r#"{"permission_id":"00000000-0000-0000-0000-000000000000"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"]);
}

#[tokio::test]
async fn update_organization_service_account_role() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .update_organization_service_account_role(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_service_account_role() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_organization_service_account_role(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_organization_user_grants() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]"#,
    );
    client
        .authorization()
        .list_organization_user_grants(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"]);
}

#[tokio::test]
async fn create_organization_user_grant() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}"#,
    );
    client
        .authorization()
        .create_organization_user_grant(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateGrantRequestBody>(
                r#"{"permission_id":"00000000-0000-0000-0000-000000000000"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"]);
}

#[tokio::test]
async fn list_organization_user_role_bindings() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"role_id":"00000000-0000-0000-0000-000000000000","role_is_system":true,"role_name":"sample","scope":{"type":"organization"},"source":"sample"}]"#,
    );
    client
        .authorization()
        .list_organization_user_role_bindings(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/role-bindings"]);
}

#[tokio::test]
async fn list_organization_user_roles() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client
        .authorization()
        .list_organization_user_roles(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles"]);
}

#[tokio::test]
async fn update_organization_user_role() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .update_organization_user_role(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_user_role() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_organization_user_role(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_permissions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","key":"sample","resource_type":"sample"}]"#,
    );
    client.authorization().list_permissions().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/permissions"]);
}

#[tokio::test]
async fn list_resource_families() {
    let (client, requests) = mock(200, Some("application/json"), r#"[{"family":"sample"}]"#);
    client
        .authorization()
        .list_resource_families()
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/resource-families"]);
}

#[tokio::test]
async fn create_role() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .authorization()
        .create_role(decode::<hyperfluid::models::CreateRoleRequestBody>(
            r#"{"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
        ))
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/roles"]);
}

#[tokio::test]
async fn retrieve_role() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .authorization()
        .retrieve_role("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update_role() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .authorization()
        .update_role(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateRoleRequestBody>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete_role() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_role("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn list_role_permissions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","key":"sample","resource_type":"sample"}]"#,
    );
    client
        .authorization()
        .list_role_permissions("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions"]
    );
}

#[tokio::test]
async fn update_role_permissions() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .update_role_permissions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetRolePermissionsRequestBody>(
                r#"{"permission_ids":["00000000-0000-0000-0000-000000000000"]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions"]
    );
}

#[tokio::test]
async fn update_role_permission() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .update_role_permission(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_role_permission() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .authorization()
        .delete_role_permission(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
