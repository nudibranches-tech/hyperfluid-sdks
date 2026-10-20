// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}"#,
    );
    client
        .dev_workstations_agent_chat()
        .permission_policy()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}"#,
    );
    client
        .dev_workstations_agent_chat()
        .permission_policy()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdatePermissionPolicyRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"]);
}

#[tokio::test]
async fn reset_session() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .permission_policy()
        .reset_session("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session"]);
}
