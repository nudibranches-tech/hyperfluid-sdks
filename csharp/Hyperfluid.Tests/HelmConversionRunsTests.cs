// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class HelmConversionRunsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"branch\":\"sample\",\"bundle_accepted\":true,\"chart_path\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"deliver\":false,\"engine\":\"local\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"output_dir\":\"sample\",\"ref\":\"sample\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"cancelled\"}]"
        );
        await mock.Client.HelmConversion.Runs.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"branch\":\"sample\",\"bundle_accepted\":true,\"chart_path\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"deliver\":false,\"engine\":\"local\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"output_dir\":\"sample\",\"ref\":\"sample\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"cancelled\"}"
        );
        await mock.Client.HelmConversion.Runs.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.StartHelmConversionRunRequest>(
                "{\"chart_path\":\"sample\",\"engine\":\"claudeCode\",\"repository_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs",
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
            "{\"branch\":\"sample\",\"bundle_accepted\":true,\"chart_path\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"deliver\":false,\"engine\":\"local\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"output_dir\":\"sample\",\"ref\":\"sample\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"cancelled\"}"
        );
        await mock.Client.HelmConversion.Runs.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Cancel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"branch\":\"sample\",\"bundle_accepted\":true,\"chart_path\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"deliver\":false,\"engine\":\"local\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"output_dir\":\"sample\",\"ref\":\"sample\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"cancelled\"}"
        );
        await mock.Client.HelmConversion.Runs.CancelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Download()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await using var body = await mock.Client.HelmConversion.Runs.DownloadAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal("sample", System.Text.Encoding.UTF8.GetString(await body.ReadAsBytesAsync()));
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/download",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListFiles()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"content\":\"sample\",\"path\":\"sample\",\"sha256\":\"sample\"}]"
        );
        await mock.Client.HelmConversion.Runs.ListFilesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/files",
            },
            mock.Requests
        );
    }
}
