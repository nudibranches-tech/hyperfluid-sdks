// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"sample","questions":[{"custom":false,"header":"sample","multiple":true,"options":[{"description":"sample","label":"sample"}],"question":"sample"}],"session_id":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .questions()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions"]
    );
}

#[tokio::test]
async fn reject() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .questions()
        .reject(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "rid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reject"]);
}

#[tokio::test]
async fn reply() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .questions()
        .reply(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "rid",
            decode::<hyperfluid::models::QuestionReplyRequest>(r#"{"answers":[["sample"]]}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reply"]);
}
