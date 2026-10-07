// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn edit_dev_workstation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"edited_code":"sample","model":"sample"}"#,
    );
    client
        .dev_workstations_ai()
        .edit_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AiEditRequest>(
                r#"{"instruction":"sample","selection":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai/edit"]
    );
}
