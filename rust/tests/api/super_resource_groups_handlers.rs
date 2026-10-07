// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_data_dock_resource_groups() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"catch_all_group":"sample"}"#,
    );
    client
        .super_resource_groups_handlers()
        .list_data_dock_resource_groups("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups"]
    );
}

#[tokio::test]
async fn update_data_dock_resource_groups() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .super_resource_groups_handlers()
        .update_data_dock_resource_groups(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateDataDockResourceGroupsRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups"]
    );
}
