// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_data_containers_faker_field_types() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"category":"sample","description":"sample","field_type":"sample","name":"sample"}],"templates":[{"fields":[{"field_type":"sample","name":"sample","type_name":"sample"}],"name":"sample"}]}"#,
    );
    client
        .faker_get_field_types()
        .list_data_containers_faker_field_types()
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-containers/faker/field-types"]
    );
}
