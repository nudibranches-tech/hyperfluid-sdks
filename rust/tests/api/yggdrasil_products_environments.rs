// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}]"#,
    );
    client
        .yggdrasil()
        .products()
        .environments()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments"]);
}

#[tokio::test]
async fn list_history() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"pin":{"action":"return","at":"2023-12-31T23:59:59.999-05:30","environment":"staging","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}}]"#,
    );
    client
        .yggdrasil()
        .products()
        .environments()
        .list_history(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/history"]);
}

#[tokio::test]
async fn update_secret() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .yggdrasil()
        .products()
        .environments()
        .update_secret(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "staging".into(),
            "resource_id",
            decode::<hyperfluid::models::SetSecretValueRequest>(r#"{"value":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/secrets/resource_id"]);
}

#[tokio::test]
async fn data_delete() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}"#,
    );
    client
        .yggdrasil()
        .products()
        .environments()
        .data_delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "staging".into(),
            decode::<hyperfluid::models::ConfirmRequest>(r#"{"confirm":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/data/delete"]);
}

#[tokio::test]
async fn decommission() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}"#,
    );
    client
        .yggdrasil()
        .products()
        .environments()
        .decommission(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "staging".into(),
            decode::<hyperfluid::models::ConfirmRequest>(r#"{"confirm":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/decommission"]);
}

#[tokio::test]
async fn pin() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}"#,
    );
    client
        .yggdrasil()
        .products()
        .environments()
        .pin(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "staging".into(),
            decode::<hyperfluid::models::PinRequest>(
                r#"{"release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/pin"]);
}
