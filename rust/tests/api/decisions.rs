// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn decide_model_serving() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"answers":[{"index":-2147483648,"options":[{"label":"sample","probability":12345.6789012345}],"type":"score"}],"id":"sample","model":"sample","object":"sample","usage":{"decisions":2147483647,"prompt_tokens":-9007199254740993}}"#,
    );
    client
        .decisions()
        .decide_model_serving(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::DecisionRequest>(
                r#"{"questions":[{"question":"sample","type":"noul"}],"state":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name/decisions"]);
}

#[tokio::test]
async fn decide_shared_model() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"answers":[{"index":-2147483648,"options":[{"label":"sample","probability":12345.6789012345}],"type":"score"}],"id":"sample","model":"sample","object":"sample","usage":{"decisions":2147483647,"prompt_tokens":-9007199254740993}}"#,
    );
    client
        .decisions()
        .decide_shared_model(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::DecisionRequest>(
                r#"{"questions":[{"question":"sample","type":"noul"}],"state":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions"]);
}
