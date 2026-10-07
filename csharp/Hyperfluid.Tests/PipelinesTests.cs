// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class PipelinesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":true,\"suspended\":true,\"type\":\"sample\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.Pipelines.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines" },
            mock.Requests
        );
    }

    [Fact]
    public async Task GetPipelinesStats()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"active\":-9007199254740993,\"by_type\":[{\"count\":-9007199254740993,\"type\":\"sample\"}],\"recent\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"org_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":false,\"suspended\":false,\"type\":\"sample\"}],\"suspended\":9007199254740993,\"total\":-9007199254740993}"
        );
        await mock.Client.Pipelines.GetPipelinesStatsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/stats" },
            mock.Requests
        );
    }

    [Fact]
    public async Task TestImapConnection()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"message\":\"sample\",\"success\":true}");
        await mock.Client.Pipelines.TestImapConnectionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TestImapConnectionRequest>(
                "{\"folder\":\"sample\",\"host\":\"sample\",\"port\":2147483647,\"username\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/test-imap-connection" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"groups\":[{\"fields\":[{\"copyable\":false,\"label\":\"sample\",\"sensitive\":false,\"value\":\"sample\"}],\"title\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"schedule\":\"sample\",\"status\":true,\"suspended\":false,\"type\":\"sample\"}"
        );
        await mock.Client.Pipelines.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Pipelines.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Pipelines.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdatePipelineRequest>("{\"suspend\":true}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateConfig()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Pipelines.UpdateConfigAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdatePipelineConfigRequest>(
                "{\"type\":\"share_point\",\"bucket_name\":\"sample\",\"source\":{\"client_id\":\"sample\",\"site_url\":\"sample\",\"tenant_id\":\"sample\"}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/config",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RefreshCredentials()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"refreshed_at\":\"2024-03-15T10:30:45.123+02:00\",\"sources\":[\"sample\"]}"
        );
        await mock.Client.Pipelines.RefreshCredentialsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refresh-credentials",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CountPipelineRefs()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Pipelines.CountPipelineRefsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Resume()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Pipelines.ResumeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/resume",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListRuns()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"runs\":[{\"average_step_duration_millis\":-9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"failures\":9007199254740993,\"files_processed\":9007199254740993,\"files_scanned\":-9007199254740993,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_heartbeat_at\":\"2023-12-31T23:59:59.999-05:30\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"run_duration_millis\":-9007199254740993,\"status\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.Pipelines.ListRunsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveRun()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"run\":{\"average_step_duration_millis\":-9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"failures\":9007199254740993,\"files_processed\":9007199254740993,\"files_scanned\":-9007199254740993,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_heartbeat_at\":\"2023-12-31T23:59:59.999-05:30\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"run_duration_millis\":-9007199254740993,\"status\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}}"
        );
        await mock.Client.Pipelines.RetrieveRunAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListRunLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Pipelines.ListRunLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task GetPipelineStats()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"completed_runs\":-9007199254740993,\"failed_runs\":9007199254740993,\"total_failures\":9007199254740993,\"total_runs\":-9007199254740993}"
        );
        await mock.Client.Pipelines.GetPipelineStatsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Suspend()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Pipelines.SuspendAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/suspend",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Trigger()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Pipelines.TriggerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/trigger",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CountRefs()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Pipelines.CountRefsAsync(PerseidMock.Decode<global::Hyperfluid.Models.CountRefRequest>("{}"));
        Assert.Equal(new[] { "POST /api/v1/refs/count" }, mock.Requests);
    }

    [Fact]
    public async Task ListRefsList()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"attempts\":-9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"key\":\"sample\",\"pipeline_checksum\":\"sample\",\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.Pipelines.ListRefsListAsync();
        Assert.Equal(new[] { "GET /api/v1/refs/list" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateRef()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"attempts\":-9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"key\":\"sample\",\"pipeline_checksum\":\"sample\",\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Pipelines.UpdateRefAsync(
            "key",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateRefRequest>(
                "{\"attempts\":-9007199254740993,\"key\":\"sample\",\"pipeline_checksum\":\"sample\",\"pipeline_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"skipped\"}"
            )
        );
        Assert.Equal(new[] { "PUT /api/v1/refs/key" }, mock.Requests);
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":true,\"suspended\":false,\"type\":\"sample\"}"
        );
        await mock.Client.Pipelines.CreateAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreatePipelineRequestV2>(
                "{\"type\":\"file_sorter\",\"classification\":{\"labels\":[{\"type\":\"static\",\"description\":\"sample\",\"id\":\"sample\"}],\"model_name\":\"sample\"},\"destination\":{},\"metadata_storage\":{\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"schema_name\":\"sample\",\"table_name\":\"sample\"},\"pipeline\":{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"organization_slug\":\"sample\"},\"routing\":{},\"source\":{\"type\":\"data_container\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\"}}"
            )
        );
        Assert.Equal(new[] { "POST /api/v2/pipelines" }, mock.Requests);
    }
}
