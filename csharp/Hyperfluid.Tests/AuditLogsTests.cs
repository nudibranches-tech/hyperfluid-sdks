// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AuditLogsTests
{
    [Fact]
    public async Task GetAuditLogHandler()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"actor_kind\":\"unknown\",\"columns_accessed\":[\"sample\"],\"event_type\":\"sample\",\"id\":\"sample\",\"kind\":\"event\",\"oauth_id\":\"sample\",\"resources\":[\"sample\"],\"timestamp\":\"2023-12-31T23:59:59.999-05:30\"}],\"meta\":{\"current_page\":-123456789,\"first_page\":-123456789,\"first_page_url\":\"sample\",\"last_page\":123456789,\"last_page_url\":\"sample\",\"next_page\":123456789,\"per_page\":2147483647,\"total\":123456789}}"
        );
        await mock.Client.AuditLogs.GetAuditLogHandlerAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveFreshness()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.AuditLogs.RetrieveFreshnessAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/freshness" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveLive()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"actor_kind\":\"service_account\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"event\":{\"type\":\"data_dock_opa_evaluation\",\"data\":{\"decision_id\":\"sample\",\"labels\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"path\":\"sample\",\"requested_by\":\"sample\",\"timestamp\":\"sample\"}},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"oauth_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"original_timestamp\":\"2024-03-15T10:30:45.123+02:00\"}]}"
        );
        await mock.Client.AuditLogs.RetrieveLiveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/live" }, mock.Requests);
    }

    [Fact]
    public async Task ListSecurityDecisions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"logs\":[{\"decision\":\"sample\",\"evaluated_switches\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"operation\":\"sample\",\"resource_path\":\"sample\",\"resource_type\":\"sample\",\"user_context\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"user_id\":\"sample\"}]}"
        );
        await mock.Client.AuditLogs.ListSecurityDecisionsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-logs/security-decisions" },
            mock.Requests
        );
    }
}
