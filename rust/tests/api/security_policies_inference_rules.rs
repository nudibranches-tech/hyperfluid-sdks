// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"available":false,"known_certifications":["sample"],"platform_certifications":["sample"],"rules":[{"default_value":{"type":"bool","value":false},"own_value":{"type":"bool","value":true},"platform_scoped":true,"policy":"container_apps_git_auto_sync","requires":["crd_docs"],"source":"organization","value":{"type":"bool","value":false}}],"tag_requirements":[{"certifications":["sample"],"tag":"sample"}]}"#,
    );
    client
        .security_policies()
        .inference_rules()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"available":false,"known_certifications":["sample"],"platform_certifications":["sample"],"rules":[{"default_value":{"type":"bool","value":false},"own_value":{"type":"bool","value":true},"platform_scoped":true,"policy":"container_apps_git_auto_sync","requires":["crd_docs"],"source":"organization","value":{"type":"bool","value":false}}],"tag_requirements":[{"certifications":["sample"],"tag":"sample"}]}"#,
    );
    client
        .security_policies()
        .inference_rules()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetInferenceRulesBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules"]);
}
