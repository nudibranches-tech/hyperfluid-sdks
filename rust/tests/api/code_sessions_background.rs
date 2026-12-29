// this file is @generated
use crate::mock;

#[tokio::test]
async fn create() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .code()
        .sessions()
        .background()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/background"]);
}

#[tokio::test]
async fn abort() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .code()
        .sessions()
        .background()
        .abort(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "command_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/background/command_id/abort"]);
}
