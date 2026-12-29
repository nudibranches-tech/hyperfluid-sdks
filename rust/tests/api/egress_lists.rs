// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}]"#,
    );
    client
        .egress()
        .lists()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}"#,
    );
    client
        .egress()
        .lists()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateEgressListRequest>(r#"{"rules":[{}]}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}"#,
    );
    client
        .egress()
        .lists()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "list_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}"#,
    );
    client
        .egress()
        .lists()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "list_name",
            decode::<hyperfluid::models::UpdateEgressListRequest>(r#"{"rules":[{}]}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .egress()
        .lists()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "list_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"]);
}

#[tokio::test]
async fn retrieve_impact() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attached":[{"kind":"sample","name":"sample"}],"count":123456789}"#,
    );
    client
        .egress()
        .lists()
        .retrieve_impact(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "list_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/impact"]);
}
