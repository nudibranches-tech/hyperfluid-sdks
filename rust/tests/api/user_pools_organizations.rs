// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":false}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":true,"sso_required":true},"slug":"sample"}],"total":9007199254740993}"#,
    );
    client
        .user_pools()
        .organizations()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "pool_name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}"#,
    );
    client
        .user_pools()
        .organizations()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "pool_name",
            decode::<hyperfluid::models::OrganizationCreate>(
                r#"{"name":"sample","slug":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}"#,
    );
    client
        .user_pools()
        .organizations()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "pool_name",
            "org_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .user_pools()
        .organizations()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "pool_name",
            "org_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}"#,
    );
    client
        .user_pools()
        .organizations()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "pool_name",
            "org_id",
            decode::<hyperfluid::models::CustomerOrganizationUpdate>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"]);
}

#[tokio::test]
async fn update_connection() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}"#,
    );
    client.user_pools().organizations().update_connection("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "pool_name", "org_id", decode::<hyperfluid::models::OrganizationConnectionSpec>(r#"{"client_id":"sample","client_secret":"sample","display_name":"sample","preset":"Microsoft"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection"]);
}

#[tokio::test]
async fn delete_connection() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}"#,
    );
    client
        .user_pools()
        .organizations()
        .delete_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "pool_name",
            "org_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection"]);
}

#[tokio::test]
async fn verify_domain() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"domains":[{"name":"sample","verification_record_name":"sample","verification_record_value":"sample","verified":true}],"id":"sample","members":9007199254740993,"name":"sample","policies":{"mfa_required":false,"sso_required":true},"slug":"sample"}"#,
    );
    client
        .user_pools()
        .organizations()
        .verify_domain(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "pool_name",
            "org_id",
            "domain",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/domains/domain/verify"]);
}
