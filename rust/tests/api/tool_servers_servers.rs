// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"offered":[{"available":false,"certifications":[{"name":"sample","state":"ends_soon","valid_until":"sample"}],"credential_mode":"platform","display_name":"sample","entry":"sample","limits":{"argument_bytes":-9007199254740993,"call_duration_seconds":-2147483648,"in_flight_per_key":123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":-123456789,"result_bytes":-9007199254740993},"missing_certifications":["sample"],"run_by_platform":false,"suggested_name":"sample","suspended_by_platform":false,"tools":[{"effect":"write","name":"sample"}]}],"servers":[{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"credential_missing","tools_approved":9007199254740993,"tools_enabled":9007199254740993,"write_tools_enabled":9007199254740993}],"write_tools_allowed":false}"#,
    );
    client
        .tool_servers()
        .servers()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers"]
    );
}

#[tokio::test]
async fn enable_mcp() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}"#,
    );
    client
        .tool_servers()
        .servers()
        .enable_mcp(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::EnableMcpServerBody>(r#"{"entry":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}"#,
    );
    client
        .tool_servers()
        .servers()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}"#,
    );
    client
        .tool_servers()
        .servers()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::UpdateMcpServerBody>(
                r#"{"choices":{},"generation":9007199254740993}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .tool_servers()
        .servers()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"]);
}

#[tokio::test]
async fn list_calls() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"calls":[{"at":"2023-12-31T23:59:59.999-05:30","call_id":"00000000-0000-0000-0000-000000000000","caller":{"id":"00000000-0000-0000-0000-000000000000","kind":"service_account"},"repeated":123456789,"state":"unknown"}],"complete_through":"2024-03-15T10:30:45.123+02:00","freshness":"late","since":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .tool_servers()
        .servers()
        .list_calls(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/calls"]);
}

#[tokio::test]
async fn update_credential() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}"#,
    );
    client
        .tool_servers()
        .servers()
        .update_credential(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::SetMcpCredentialBody>(
                r#"{"target_generation":-9007199254740993,"token":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential"]);
}

#[tokio::test]
async fn delete_credential() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}"#,
    );
    client
        .tool_servers()
        .servers()
        .delete_credential(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential"]);
}

#[tokio::test]
async fn resume() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}"#,
    );
    client
        .tool_servers()
        .servers()
        .resume(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/resume"]);
}

#[tokio::test]
async fn suspend() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}"#,
    );
    client
        .tool_servers()
        .servers()
        .suspend(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/suspend"]);
}
