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
            "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":true,\"suspended\":false,\"type\":\"sample\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.Pipelines.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines" },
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
    public async Task TestS3Connection()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"message\":\"sample\",\"success\":true}");
        await mock.Client.Pipelines.TestS3ConnectionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TestS3ConnectionRequest>(
                "{\"bucket_name\":\"sample\",\"credentials_secret\":{\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"secret_id\":\"00000000-0000-0000-0000-000000000000\"},\"endpoint\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/test-s3-connection" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"groups\":[{\"fields\":[{\"copyable\":false,\"label\":\"sample\",\"sensitive\":true,\"value\":\"sample\"}],\"title\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"schedule\":\"sample\",\"status\":false,\"suspended\":true,\"type\":\"sample\"}"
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
    public async Task RetrieveConfig()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"config\":{\"type\":\"share_point\",\"source\":{\"client_id\":\"sample\",\"site_url\":\"sample\",\"tenant_id\":\"sample\"}},\"literal_credentials\":[\"sample\"],\"name\":\"sample\",\"pipeline_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"pipeline_type\":\"HephaistosPdfeed\",\"schedule\":\"sample\",\"scope\":\"schedule_only\"}"
        );
        await mock.Client.Pipelines.RetrieveConfigAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/config",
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
                "{\"type\":\"share_point\",\"source\":{\"client_id\":\"sample\",\"site_url\":\"sample\",\"tenant_id\":\"sample\"}}"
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
    public async Task UpdateEgress()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Pipelines.UpdateEgressAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetPipelineEgressRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOffPeak()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Pipelines.UpdateOffPeakAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetPipelineOffPeakRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/off-peak",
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
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":false,\"suspended\":true,\"type\":\"sample\"}"
        );
        await mock.Client.Pipelines.CreateAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreatePipelineRequestV2>(
                "{\"type\":\"file_sorter\",\"classification\":{\"labels\":[{\"type\":\"static\",\"description\":\"sample\",\"id\":\"sample\"}],\"model_name\":\"sample\"},\"destination\":{},\"metadata_storage\":{\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"schema_name\":\"sample\",\"table_name\":\"sample\"},\"pipeline\":{\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_slug\":\"sample\"},\"routing\":{},\"source\":{\"type\":\"data_container\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\"}}"
            )
        );
        Assert.Equal(new[] { "POST /api/v2/pipelines" }, mock.Requests);
    }
}
