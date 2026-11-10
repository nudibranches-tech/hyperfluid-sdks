// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"actions":["block_deploy"],"alert_level":"warning","conditions":{},"enabled":false,"grace_minutes":2147483647,"id":"sample","mode":"enforce","name":"sample","origin":"platform"}"#,
    );
    client
        .workload_security()
        .cve_policies()
        .rules()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CveRuleInput>(
                r#"{"actions":["block_deploy"],"conditions":{},"mode":"enforce","name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"actions":["block_deploy"],"alert_level":"warning","conditions":{},"enabled":false,"grace_minutes":2147483647,"id":"sample","mode":"enforce","name":"sample","origin":"platform"}"#,
    );
    client
        .workload_security()
        .cve_policies()
        .rules()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CveRuleInput>(
                r#"{"actions":["block_deploy"],"conditions":{},"mode":"enforce","name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .workload_security()
        .cve_policies()
        .rules()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
