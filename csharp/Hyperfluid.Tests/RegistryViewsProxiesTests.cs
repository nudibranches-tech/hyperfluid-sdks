// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RegistryViewsProxiesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"proxies\":[{\"name\":\"sample\",\"ready\":false,\"remote_url\":\"sample\"}]}"
        );
        await mock.Client.RegistryViews.Proxies.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies",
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
            "{\"name\":\"sample\",\"ready\":false,\"remote_url\":\"sample\"}"
        );
        await mock.Client.RegistryViews.Proxies.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateRegistryProxyRequestBody>(
                "{\"name\":\"sample\",\"remote_url\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.RegistryViews.Proxies.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "upstream"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies/upstream",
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
            "{\"name\":\"sample\",\"ready\":false,\"remote_url\":\"sample\"}"
        );
        await mock.Client.RegistryViews.Proxies.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "upstream",
            PerseidMock.Decode<global::Hyperfluid.Models.PatchRegistryProxyRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies/upstream",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListImages()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"images\":[{\"digest\":\"sample\",\"first_synced_at\":\"2023-12-31T23:59:59.999-05:30\",\"last_synced_at\":\"2024-03-15T10:30:45.123+02:00\",\"pull_reference\":\"sample\",\"repository\":\"sample\",\"source\":\"sample\",\"upstream_reference\":\"sample\"}]}"
        );
        await mock.Client.RegistryViews.Proxies.ListImagesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "upstream"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies/upstream/images",
            },
            mock.Requests
        );
    }
}
