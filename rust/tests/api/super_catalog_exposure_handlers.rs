// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_data_dock_catalog_exposure() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"exposed_tables":-2147483648,"exposure_mode":"all","tables":[{"column_count":123456789,"exposed":false,"schema_name":"sample","table_name":"sample"}],"total_tables":123456789}"#,
    );
    client
        .super_catalog_exposure_handlers()
        .retrieve_data_dock_catalog_exposure(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "catalog_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure"]);
}

#[tokio::test]
async fn update_data_dock_catalog_exposure() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .super_catalog_exposure_handlers()
        .update_data_dock_catalog_exposure(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "catalog_name",
            decode::<hyperfluid::models::UpdateCatalogExposureRequestBody>(
                r#"{"exposure_mode":"selected"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure"]);
}
