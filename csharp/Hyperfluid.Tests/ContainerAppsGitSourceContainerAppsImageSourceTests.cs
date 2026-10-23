// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ContainerAppsGitSourceContainerAppsImageSourceTests
{
    [Fact]
    public async Task Check()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"requested_at\":\"sample\"}");
        await mock.Client.ContainerAppsGitSource.ContainerApps.ImageSource.CheckAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/check",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Detach()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerAppsGitSource.ContainerApps.ImageSource.DetachAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DetachImageSourceRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/detach",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Sync()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"requested_at\":\"sample\"}");
        await mock.Client.ContainerAppsGitSource.ContainerApps.ImageSource.SyncAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SyncImageSourceRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/sync",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListSyncs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"attempts\":-123456789,\"first_seen_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"no_change\",\"last_seen_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.ContainerAppsGitSource.ContainerApps.ImageSource.ListSyncsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/syncs",
            },
            mock.Requests
        );
    }
}
