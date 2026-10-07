// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RegistryViewsTests
{
    [Fact]
    public async Task RetrieveOrganizationHarborRegistryCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"repositories\":[{\"harbor\":\"sample\",\"image\":\"sample\",\"project\":\"sample\",\"repository\":\"sample\"}]}"
        );
        await mock.Client.RegistryViews.RetrieveOrganizationHarborRegistryCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/catalog",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationHarborRegistry()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"schedule\":\"sample\",\"suspended\":true}");
        await mock.Client.RegistryViews.RetrieveOrganizationHarborRegistryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RegistryOrganizationHarbor()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.RegistryViews.RegistryOrganizationHarborAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationHarborRegistryProjectImage()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.RegistryViews.DeleteOrganizationHarborRegistryProjectImageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationHarborRegistryProjectImageManifest()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.RegistryViews.DeleteOrganizationHarborRegistryProjectImageManifestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image",
            "digest"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/manifests/digest",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationHarborRegistryProjectImageScan()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"counts\":{\"critical\":-123456789,\"high\":-2147483648,\"low\":2147483647,\"medium\":2147483647,\"unknown\":-2147483648},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"digest\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"registry_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"repository\":\"sample\",\"status\":\"succeeded\",\"trigger\":\"push\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.RegistryViews.RetrieveOrganizationHarborRegistryProjectImageScanAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ScanOrganizationHarborRegistryProjectImage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"counts\":{\"critical\":-123456789,\"high\":-2147483648,\"low\":2147483647,\"medium\":2147483647,\"unknown\":-2147483648},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"digest\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"registry_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"repository\":\"sample\",\"status\":\"succeeded\",\"trigger\":\"push\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.RegistryViews.ScanOrganizationHarborRegistryProjectImageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image"
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationHarborRegistryProjectImageTags()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"repository\":\"sample\",\"tags\":[{\"digest\":\"sample\",\"size_bytes\":9007199254740993,\"tag\":\"sample\"}]}"
        );
        await mock.Client.RegistryViews.ListOrganizationHarborRegistryProjectImageTagsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/tags",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationHarborRegistryUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approximate_size_bytes\":-9007199254740993,\"byte_usage_pending\":true,\"projects\":[{\"approximate_size_bytes\":9007199254740993,\"project\":\"sample\",\"repository_count\":9007199254740993,\"tag_count\":-9007199254740993}],\"repository_count\":-9007199254740993,\"tag_count\":9007199254740993}"
        );
        await mock.Client.RegistryViews.RetrieveOrganizationHarborRegistryUsageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/usage",
            },
            mock.Requests
        );
    }
}
