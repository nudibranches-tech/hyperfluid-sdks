// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn get_organization_egress() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}"#,
    );
    client
        .egress()
        .get_organization_egress("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"]
    );
}

#[tokio::test]
async fn set_organization_egress() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}"#,
    );
    client
        .egress()
        .set_organization_egress(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetOrganizationEgressRequest>(
                r#"{"follows_platform":true}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"]
    );
}

#[tokio::test]
async fn retrieve_explain() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"destination":"sample","verdict":"allowed"}"#,
    );
    client
        .egress()
        .retrieve_explain(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/explain"]
    );
}

#[tokio::test]
async fn retrieve_mode() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"tenant_mode":"Audit"}"#);
    client
        .egress()
        .retrieve_mode("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/mode"]
    );
}

#[tokio::test]
async fn accept_offer() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"dropped_applied":["sample"],"follows_platform":true,"items":[{"applied":true,"destination":"sample","rule":{},"source":"platform"}],"list_missing":true,"offers":[{"applied":false,"platform_rule":"sample","rules":[{}]}],"openings":[{"platform_rule":"sample","required":true,"rules":[{}],"source":"storage_backend"}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]},"required":[{"platform_rule":"sample","rules":[{}]}]}"#,
    );
    client
        .egress()
        .accept_offer(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "platform_rule",
            decode::<hyperfluid::models::AcceptEgressOfferRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/offers/platform_rule/accept"]);
}

#[tokio::test]
async fn get_harbor_egress() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"follows_organization":false,"items":[{"applied":false,"destination":"sample","rule":{},"source":"organization_entry"}],"list_missing":false,"lists":[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"expired"}],"name":"sample","resource_version":"sample"}],"not_covered":[{"rule":{}}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]}}"#,
    );
    client
        .egress()
        .get_harbor_egress(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"]);
}

#[tokio::test]
async fn set_harbor_egress() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"follows_organization":false,"items":[{"applied":false,"destination":"sample","rule":{},"source":"organization_entry"}],"list_missing":false,"lists":[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"expired"}],"name":"sample","resource_version":"sample"}],"not_covered":[{"rule":{}}],"report":{"invalid":["sample"],"missing_platform_rules":["sample"],"not_covered":["sample"]}}"#,
    );
    client
        .egress()
        .set_harbor_egress(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetHarborEgressRequest>(
                r#"{"follows_organization":true}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"]);
}

#[tokio::test]
async fn list_dropped() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"count":-9007199254740993,"destination":"sample","kind":"sample","last_seen":"sample"}]"#,
    );
    client
        .egress()
        .list_dropped(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/dropped"]);
}

#[tokio::test]
async fn list_managers() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"display_name":"sample","kind":"sample"}]"#,
    );
    client
        .egress()
        .list_managers(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/managers"]);
}
