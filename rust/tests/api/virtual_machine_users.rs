// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_virtual_machine_users() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","has_password":true,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","username":"sample","virtual_machine_id":"00000000-0000-0000-0000-000000000000"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .virtual_machine_users()
        .list_organization_virtual_machine_users(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"]);
}

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
    );
    client
        .virtual_machine_users()
        .create_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateVirtualMachineUserCrdRequestBody>(
                r#"{"username":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/crd"]);
}

#[tokio::test]
async fn list_organization_virtual_machine_users_tags() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"tags":["sample"]}"#);
    client
        .virtual_machine_users()
        .list_organization_virtual_machine_users_tags(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/tags"]);
}

#[tokio::test]
async fn retrieve_organization_virtual_machine_user() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
    );
    client
        .virtual_machine_users()
        .retrieve_organization_virtual_machine_user(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_organization_virtual_machine_user() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
    );
    client
        .virtual_machine_users()
        .update_organization_virtual_machine_user(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PatchVirtualMachineUserRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_virtual_machine_user_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .virtual_machine_users()
        .delete_organization_virtual_machine_user_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}
