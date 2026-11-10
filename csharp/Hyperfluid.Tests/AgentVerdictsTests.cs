// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AgentVerdictsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"active\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"evidence\":{\"rule\":\"looping_agent\",\"count\":123456789,\"fingerprint\":\"sample\",\"threshold\":-123456789,\"window_end\":\"2024-03-15T10:30:45.123+02:00\",\"window_start\":\"2023-12-31T23:59:59.999-05:30\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"rule\":\"looping_agent\",\"service_account_id\":\"00000000-0000-0000-0000-000000000000\"}]"
        );
        await mock.Client.AgentVerdicts.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Lift()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"active\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"evidence\":{\"rule\":\"looping_agent\",\"count\":123456789,\"fingerprint\":\"sample\",\"threshold\":-123456789,\"window_end\":\"2024-03-15T10:30:45.123+02:00\",\"window_start\":\"2023-12-31T23:59:59.999-05:30\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"rule\":\"looping_agent\",\"service_account_id\":\"00000000-0000-0000-0000-000000000000\"}"
        );
        await mock.Client.AgentVerdicts.LiftAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.LiftAgentVerdictBody>("{\"reason\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts/3fa85f64-5717-4562-b3fc-2c963f66afa6/lift",
            },
            mock.Requests
        );
    }
}
