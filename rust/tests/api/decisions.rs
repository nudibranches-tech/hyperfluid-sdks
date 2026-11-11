// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn decide_model_serving() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"answers":{"alpha":{"type":"choice","choice":"sample","confidence":0.1,"probabilities":{"alpha":0.1}}},"model":"sample","usage":{"input_tokens":-9007199254740993,"output_tokens":-9007199254740993}}"#,
    );
    client.decisions().decide_model_serving("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "name", decode::<hyperfluid::models::SystemOneRequest>(r#"{"questions":{"alpha":{"type":"choice"}},"state":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name/decisions"]);
}

#[tokio::test]
async fn decide_shared_model() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"answers":{"alpha":{"type":"choice","choice":"sample","confidence":0.1,"probabilities":{"alpha":0.1}}},"model":"sample","usage":{"input_tokens":-9007199254740993,"output_tokens":-9007199254740993}}"#,
    );
    client.decisions().decide_shared_model("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "name", decode::<hyperfluid::models::SystemOneRequest>(r#"{"questions":{"alpha":{"type":"choice"}},"state":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions"]);
}
