// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .changes()
        .describe()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe"]);
}

#[tokio::test]
async fn assistant() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .changes()
        .describe()
        .assistant(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/assistant"]);
}

#[tokio::test]
async fn drop() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .changes()
        .describe()
        .drop(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DropDescribeRequest>(r#"{"ids":["sample"]}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/drop"]);
}

#[tokio::test]
async fn keep() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .changes()
        .describe()
        .keep(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::KeepDescribeRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/keep"]);
}
