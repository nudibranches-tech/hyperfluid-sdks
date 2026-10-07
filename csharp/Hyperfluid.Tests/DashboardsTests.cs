// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DashboardsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"draft\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"widget_count\":9007199254740993}]"
        );
        await mock.Client.Dashboards.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards" }, mock.Requests);
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}"
        );
        await mock.Client.Dashboards.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateDashboardRequest>("{\"name\":\"sample\"}")
        );
        Assert.Equal(new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards" }, mock.Requests);
    }

    [Fact]
    public async Task Copilot()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"model\":\"sample\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"sql\":\"sample\",\"title\":\"sample\"}]}"
        );
        await mock.Client.Dashboards.CopilotAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CopilotGenerateRequest>(
                "{\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/copilot" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListTrash()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"draft\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"widget_count\":9007199254740993}]"
        );
        await mock.Client.Dashboards.ListTrashAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/trash" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}"
        );
        await mock.Client.Dashboards.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}"
        );
        await mock.Client.Dashboards.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateDashboardRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Dashboards.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Duplicate()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}"
        );
        await mock.Client.Dashboards.DuplicateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DuplicateDashboardRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/duplicate",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CheckHealth()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"ok\":true,\"title\":\"sample\",\"widget_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}]"
        );
        await mock.Client.Dashboards.CheckHealthAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/health",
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
        await mock.Client.Dashboards.RestoreAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Transfer()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}"
        );
        await mock.Client.Dashboards.TransferAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TransferDashboardRequest>(
                "{\"new_owner_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/transfer",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListVersions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"version_no\":123456789,\"widget_count\":-9007199254740993}]"
        );
        await mock.Client.Dashboards.ListVersionsAsync(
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
    public async Task RestoreVersion()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}"
        );
        await mock.Client.Dashboards.RestoreVersionAsync(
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
