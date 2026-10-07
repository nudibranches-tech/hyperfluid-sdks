// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"users":[{"attributes":["sample"],"user_id":"00000000-0000-0000-0000-000000000000"}]}"#,
    );
    client
        .user_attributes()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-attributes"]
    );
}

#[tokio::test]
async fn list_organization_user_attributes() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attributes":["sample"]}"#,
    );
    client
        .user_attributes()
        .list_organization_user_attributes(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"]);
}

#[tokio::test]
async fn update_organization_user_attributes() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .user_attributes()
        .update_organization_user_attributes(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetUserAttributesRequest>(r#"{"attributes":["sample"]}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"]);
}

#[tokio::test]
async fn create_organization_user_attribute() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .user_attributes()
        .create_organization_user_attribute(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AddUserAttributeRequest>(r#"{"attribute":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"]);
}

#[tokio::test]
async fn delete_organization_user_attribute() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .user_attributes()
        .delete_organization_user_attribute(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "attribute",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute"]);
}
