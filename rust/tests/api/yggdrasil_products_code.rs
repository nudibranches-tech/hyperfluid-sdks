// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_tree() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"files":[{"path":"sample","size":-9007199254740993}],"rev":"sample","root":"sample","sha":"sample"}"#,
    );
    client
        .yggdrasil()
        .products()
        .code()
        .retrieve_tree(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/tree"]);
}
