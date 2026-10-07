// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_data_dock_internet_exposure() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"desired_exposed":false,"state":"exposed"}"#,
    );
    client
        .super_internet_exposure_handlers()
        .retrieve_data_dock_internet_exposure(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure"]
    );
}

#[tokio::test]
async fn update_data_dock_internet_exposure() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .super_internet_exposure_handlers()
        .update_data_dock_internet_exposure(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateDataDockInternetExposureRequestBody>(
                r#"{"expose_to_internet":false}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure"]
    );
}
