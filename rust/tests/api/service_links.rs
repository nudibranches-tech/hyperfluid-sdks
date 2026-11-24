// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_organization_harbor_environment_map() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"links":[{"consumer":{"kind":"Trino","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":123456789,"protocol":"sample"}],"ready":false,"target":{"kind":"HfKeyValueCache","name":"sample"},"target_port_names":["sample"]}],"services":[{"exposed":false,"kind":"Pipeline","name":"sample"}]}"#,
    );
    client
        .service_links()
        .retrieve_organization_harbor_environment_map(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/environment-map"]);
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"consumer":{"kind":"DevWorkstation","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":-2147483648,"protocol":"sample"}],"ready":false,"target":{"kind":"HfRabbitMq","name":"sample"},"target_port_names":["sample"]}]"#,
    );
    client
        .service_links()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"consumer":{"kind":"DevWorkstation","name":"sample"},"harbor":{"name":"sample"},"name":"sample","ports":[{"port":-2147483648,"protocol":"sample"}],"ready":false,"target":{"kind":"HfRabbitMq","name":"sample"},"target_port_names":["sample"]}"#,
    );
    client.service_links().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateServiceLinkRequestBody>(r#"{"consumer":{"kind":"DevWorkstation","name":"sample"},"target":{"kind":"HfRabbitMq","name":"sample"}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .service_links()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links/name"]);
}
