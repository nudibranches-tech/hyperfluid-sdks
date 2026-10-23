// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DashboardsVersionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"version_no\":123456789,\"widget_count\":-9007199254740993}]"
        );
        await mock.Client.Dashboards.Versions.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Restore()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}"
        );
        await mock.Client.Dashboards.Versions.RestoreAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            1
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions/1/restore",
            },
            mock.Requests
        );
    }
}
