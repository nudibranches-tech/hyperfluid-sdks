// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AuditLogsSecurityDecisionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"logs\":[{\"decision\":\"sample\",\"evaluated_switches\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"operation\":\"sample\",\"resource_path\":\"sample\",\"resource_type\":\"sample\",\"user_context\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"user_id\":\"sample\"}]}"
        );
        await mock.Client.AuditLogs.SecurityDecisions.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-logs/security-decisions" },
            mock.Requests
        );
    }
}
