// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"checks":[{"check":"sample","findings":-123456789,"ran":false}],"features":[{"name":"sample"}],"issues":["sample"],"languages":["sample"],"roles":[{"id":"sample","name":"sample"}],"screens":[{"components":[{"marker":"sample","name":"sample","origin":"custom"}],"failed":-123456789,"findings":2147483647,"id":"sample","journeys":[{"journey":"sample","step":-2147483648,"title":"sample"}],"key":"sample","purpose":"sample","roles":["sample"],"serves":["sample"],"states":[{"findings":[{"check":"sample","message":"sample","width":123456789}],"renders":[{"width":2147483647}],"state":"sample"}],"title":"sample","widths":[-2147483648]}],"source":{"commit_sha":"sample","places":["preview"],"version":2147483647},"sources":[{"places":["staging"],"version":-2147483648}],"translations":[{"language":"sample","screens":["sample"]}]}"#,
    );
    client
        .yggdrasil()
        .products()
        .design()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design"]);
}

#[tokio::test]
async fn upgrade() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"change":{"id":"00000000-0000-0000-0000-000000000000","number":-2147483648},"from":"sample","run_id":"00000000-0000-0000-0000-000000000000","to":"sample"}"#,
    );
    client
        .yggdrasil()
        .products()
        .design()
        .upgrade(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DesignUpgradeRequest>(r#"{"target":"template"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design/upgrade"]);
}
