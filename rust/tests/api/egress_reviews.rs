// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"harbor_id":"sample","harbor_slug":"sample","item":{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"},"list_name":"sample"}]"#,
    );
    client
        .egress()
        .reviews()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews"]
    );
}

#[tokio::test]
async fn accept() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}"#,
    );
    client
        .egress()
        .reviews()
        .accept(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "list_name",
            "item_key",
            decode::<hyperfluid::models::AcceptEgressItemRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/accept"]);
}

#[tokio::test]
async fn escalate() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}"#,
    );
    client
        .egress()
        .reviews()
        .escalate(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "list_name",
            "item_key",
            decode::<hyperfluid::models::EscalateEgressItemRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/escalate"]);
}

#[tokio::test]
async fn refuse() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}"#,
    );
    client
        .egress()
        .reviews()
        .refuse(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "list_name",
            "item_key",
            decode::<hyperfluid::models::RefuseEgressItemRequest>(r#"{"comment":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/refuse"]);
}
