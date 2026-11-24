// this file is @generated
use crate::mock;

#[tokio::test]
async fn get_red_team_environment_overview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"active_runs":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","open_findings":{"confirmed":123456789,"needs_validation":-2147483648,"rejected":123456789},"open_severities":{"critical":-2147483648,"high":-2147483648,"informational":2147483647,"low":123456789,"medium":-123456789},"repositories":-2147483648,"runs_this_month":2147483647}"#,
    );
    client
        .red_team()
        .get_red_team_environment_overview(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/overview"]);
}

#[tokio::test]
async fn get_red_team_organization_overview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"environments":[{"active_runs":-123456789,"harbor_id":"00000000-0000-0000-0000-000000000000","open_findings":{"confirmed":-2147483648,"needs_validation":-123456789,"rejected":-123456789},"open_severities":{"critical":123456789,"high":-123456789,"informational":-123456789,"low":-2147483648,"medium":2147483647},"repositories":-2147483648,"runs_this_month":123456789}]}"#,
    );
    client
        .red_team()
        .get_red_team_organization_overview("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/overview"]
    );
}
