// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_dev_harbor_egress_allowlists() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"fqdns":["sample"],"name":"sample"}]"#,
    );
    client
        .dev_workstations_egress_allowlists()
        .list_dev_harbor_egress_allowlists("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists"]
    );
}

#[tokio::test]
async fn create_dev_harbor_egress_allowlist() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"fqdns":["sample"],"name":"sample"}"#,
    );
    client
        .dev_workstations_egress_allowlists()
        .create_dev_harbor_egress_allowlist(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateOrUpdateEgressAllowlistRequest>(
                r#"{"fqdns":["sample"]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists"]
    );
}

#[tokio::test]
async fn retrieve_dev_harbor_egress_allowlist() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"fqdns":["sample"],"name":"sample"}"#,
    );
    client
        .dev_workstations_egress_allowlists()
        .retrieve_dev_harbor_egress_allowlist(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"]
    );
}

#[tokio::test]
async fn update_dev_harbor_egress_allowlist() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"fqdns":["sample"],"name":"sample"}"#,
    );
    client
        .dev_workstations_egress_allowlists()
        .update_dev_harbor_egress_allowlist(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::CreateOrUpdateEgressAllowlistRequest>(
                r#"{"fqdns":["sample"]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"]
    );
}

#[tokio::test]
async fn delete_dev_harbor_egress_allowlist() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_egress_allowlists()
        .delete_dev_harbor_egress_allowlist(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"]
    );
}
