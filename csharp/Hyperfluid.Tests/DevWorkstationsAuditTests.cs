// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAuditTests
{
    [Fact]
    public async Task RetrieveDevWorkstationAudit()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"agent_requests_recorded\":false,\"file_access_recorded\":true,\"preview_posture\":\"record\",\"recording\":true,\"terminal_commands_recorded\":true}"
        );
        await mock.Client.DevWorkstationsAudit.RetrieveDevWorkstationAuditAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit" }, mock.Requests);
    }

    [Fact]
    public async Task ListDevWorkstationAuditTranscript()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"actor\":\"00000000-0000-0000-0000-000000000000\",\"event\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"00000000-0000-0000-0000-000000000000\",\"recorded_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.DevWorkstationsAudit.ListDevWorkstationAuditTranscriptAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit/transcript" },
            mock.Requests
        );
    }
}
