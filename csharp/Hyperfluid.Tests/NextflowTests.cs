// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class NextflowTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"accepts_runs\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"run_counts\":{\"active\":-9007199254740993,\"total\":-9007199254740993},\"slug\":\"sample\",\"status\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.Nextflow.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"accepts_runs\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"run_counts\":{\"active\":-9007199254740993,\"total\":-9007199254740993},\"slug\":\"sample\",\"status\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Nextflow.CreateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateNextflowCrdRequestBody>("{\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDefaults()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"head_cpu\":\"sample\",\"head_memory\":\"sample\",\"max_buckets\":-2147483648,\"max_config_bytes\":123456789,\"max_params_bytes\":-2147483648,\"max_run_name_len\":2147483647,\"nextflow_version\":\"sample\",\"run_timeout_minutes\":123456789,\"task_cpu\":\"sample\",\"task_max_pods\":2147483647,\"task_memory\":\"sample\",\"work_volume_size\":\"sample\"}"
        );
        await mock.Client.Nextflow.ListDefaultsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/defaults",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"accepts_runs\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"run_counts\":{\"active\":-9007199254740993,\"total\":-9007199254740993},\"slug\":\"sample\",\"status\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Nextflow.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"buckets\":[\"sample\"],\"config\":\"sample\",\"status\":{\"granted_buckets\":[\"sample\"],\"phase\":\"sample\",\"spec_observed\":true,\"unresolved_allowlists\":[\"sample\"]}}"
        );
        await mock.Client.Nextflow.RetrieveCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Nextflow.DeleteCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Nextflow.UpdateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchNextflowCrdRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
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
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"nextflow_id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"pipeline\":\"sample\",\"profiles\":[\"sample\"],\"status\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.Nextflow.ListRunsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateRun()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"nextflow_id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"pipeline\":\"sample\",\"profiles\":[\"sample\"],\"status\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Nextflow.CreateRunAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.LaunchNextflowRunRequestBody>("{\"pipeline\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs",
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
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"nextflow_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"pipeline\":\"sample\",\"profiles\":[\"sample\"],\"status\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Nextflow.RetrieveRunAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteRun()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Nextflow.DeleteRunAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CancelRun()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Nextflow.CancelRunAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListRunLogs()
    {
        using var mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        await using var stream = await mock.Client.Nextflow.ListRunLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListRunTasks()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"name\":\"sample\",\"phase\":\"sample\"}]");
        await mock.Client.Nextflow.ListRunTasksAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/tasks",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListRunTaskLogs()
    {
        using var mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        await using var stream = await mock.Client.Nextflow.ListRunTaskLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pod_name"
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/tasks/pod_name/logs",
            },
            mock.Requests
        );
    }
}
