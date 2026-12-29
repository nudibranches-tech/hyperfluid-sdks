// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_data_dock_catalogs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"kind":"sample","name":"sample"}]"#,
    );
    client
        .super_catalog_handlers()
        .list_data_dock_catalogs("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs"]
    );
}

#[tokio::test]
async fn create_data_dock_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"catalog_name":"sample","data_dock_slug":"sample"}"#,
    );
    client
        .super_catalog_handlers()
        .create_data_dock_catalog(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateDataDockCatalogRequest>(
                r#"{"kind":"Tpcds","name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs"]
    );
}

#[tokio::test]
async fn delete_data_dock_catalog() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .super_catalog_handlers()
        .delete_data_dock_catalog(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "catalog_name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name"]
    );
}

#[tokio::test]
async fn update_data_dock_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"kind":"sample","name":"sample"}"#,
    );
    client
        .super_catalog_handlers()
        .update_data_dock_catalog(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "catalog_name",
            decode::<hyperfluid::models::PatchDataDockCatalogRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name"]
    );
}
