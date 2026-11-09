// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_flows() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"available":false,"flows":[{"count":-9007199254740993,"declared":false,"direction":"egress","peer_namespace":"sample","peer_workload":"sample","verdict":"forwarded"}],"window":"sample"}"#,
    );
    client
        .workload_security()
        .list_flows(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/flows"]);
}

#[tokio::test]
async fn list_map_badges() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"critical":-2147483648,"exposed":true,"fixable":-2147483648,"fixable_high":123456789,"high":-2147483648,"kind":"HfKeyValueCache","name":"sample","scan_state":"scanning"}]"#,
    );
    client
        .workload_security()
        .list_map_badges(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/map-badges"]);
}

#[tokio::test]
async fn list_restarts() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"container":"sample","kind":"ComputeDock","name":"sample","namespace":"sample","pod":"sample","restart_count":-2147483648}]"#,
    );
    client
        .workload_security()
        .list_restarts(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/restarts"]);
}

#[tokio::test]
async fn retrieve_image() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"digest":"sample","findings_truncated":true,"fixable":{"critical":2147483647,"high":2147483647,"total":123456789},"image_ref":"sample","running_in":[{"kind":"ModelServing","name":"sample","namespace":"sample"}],"scan_state":"scanning","status":"failed","trigger":"scheduled"}"#,
    );
    client
        .workload_security()
        .retrieve_image(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "digest",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/images/digest"]);
}

#[tokio::test]
async fn retrieve_overview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"harbors":[{"critical":-9007199254740993,"exposed_with_critical":-9007199254740993,"fixable":9007199254740993,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","high":9007199254740993,"images":9007199254740993,"no_policy":-9007199254740993,"stale_scans":-9007199254740993,"workloads":-9007199254740993}],"pipeline":{"broken":false,"degraded":false,"disabled":false,"failed":9007199254740993,"inflight":9007199254740993,"reasons":["sample"]},"posture":{"best_risk_tier":123456789,"critical":-9007199254740993,"exposed_with_critical":9007199254740993,"fixable":-9007199254740993,"high":9007199254740993,"images":-9007199254740993,"no_policy":9007199254740993,"stale_scans":-9007199254740993,"workloads":-9007199254740993},"scanned_within_schedule_pct":-0.000123456789,"stale":[{"counts":{"critical":2147483647,"high":123456789,"low":123456789,"medium":-123456789,"unknown":123456789},"digest":"sample","fixable":{"critical":2147483647,"high":-2147483648,"total":2147483647},"image_ref":"sample","organizations":[{"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"scan_state":"stale","workloads":9007199254740993}],"workloads":[{"containers":-9007199254740993,"counts":{"critical":2147483647,"high":-123456789,"low":-123456789,"medium":2147483647,"unknown":123456789},"egress_policy":true,"exposed":true,"exposure_hosts":["sample"],"fixable":{"critical":2147483647,"high":-123456789,"total":-2147483648},"images":[{"digest":"sample","image_ref":"sample"}],"ingress_policy":true,"internal":false,"kind":"Agent","name":"sample","namespace":"sample","restart_count":-2147483648,"risk_tier":123456789,"scan_state":"scanning"}]}"#,
    );
    client
        .workload_security()
        .retrieve_overview("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/overview"]);
}

#[tokio::test]
async fn rescan() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"queued":-9007199254740993}"#,
    );
    client
        .workload_security()
        .rescan(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::OrgRescanRequestBody>(r#"{"scope":"digest"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/rescan"]);
}
