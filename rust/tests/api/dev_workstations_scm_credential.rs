// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn update_dev_workstation_scm_credential() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}"#,
    );
    client
        .dev_workstations_scm_credential()
        .update_dev_workstation_scm_credential(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ReplaceWorkstationScmCredentialRequest>(
                r#"{"scm_secret_id":"00000000-0000-0000-0000-000000000000"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential"]
    );
}

#[tokio::test]
async fn check_health() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_rotate_in_place":false,"checked_at":"2024-03-15T10:30:45.123+02:00","provider":"sample","refresh_observed":true,"remint_observed":false,"restart_observed":false,"source":"minted","state":"expired"}"#,
    );
    client
        .dev_workstations_scm_credential()
        .check_health(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/health"]
    );
}

#[tokio::test]
async fn refresh_scm_credential() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"requested_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .dev_workstations_scm_credential()
        .refresh_scm_credential(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::RefreshWorkstationScmCredentialRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/refresh"]);
}

#[tokio::test]
async fn scm_credential_restart_dev_workstation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"requested_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .dev_workstations_scm_credential()
        .scm_credential_restart_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/restart"]);
}

#[tokio::test]
async fn verify_scm_token() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"login_changed":false,"missing_scopes":["sample"],"state":"valid"}"#,
    );
    client
        .dev_workstations_scm_credential()
        .verify_scm_token(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::VerifyScmTokenRequest>(r#"{"token":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/verify"]
    );
}
