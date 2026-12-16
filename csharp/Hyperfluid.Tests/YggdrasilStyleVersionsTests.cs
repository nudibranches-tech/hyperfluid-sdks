// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilStyleVersionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"published_at\":\"2024-03-15T10:30:45.123+02:00\",\"published_by\":\"00000000-0000-0000-0000-000000000000\",\"published_by_name\":\"sample\",\"theme_sha256\":\"sample\",\"version\":2147483647}]"
        );
        await mock.Client.Yggdrasil.Style.Versions.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions",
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
            "{\"published_at\":\"2024-03-15T10:30:45.123+02:00\",\"published_by\":\"00000000-0000-0000-0000-000000000000\",\"published_by_name\":\"sample\",\"theme_sha256\":\"sample\",\"version\":2147483647,\"contrast\":{\"pairs\":[{\"bg\":\"success\",\"fg\":\"accent-strong\",\"min\":12345.6789012345,\"pass\":true,\"ratio\":0.1}],\"pass\":true},\"ui_version\":\"sample\",\"values\":{}}"
        );
        await mock.Client.Yggdrasil.Style.Versions.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            1
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions/1",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Yggdrasil.Style.Versions.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            1
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions/1",
            },
            mock.Requests
        );
    }
}
