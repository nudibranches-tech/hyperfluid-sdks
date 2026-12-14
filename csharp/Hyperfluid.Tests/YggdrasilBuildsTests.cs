// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilBuildsTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"build\":{\"commit_sha\":\"sample\",\"covered_shas\":[\"sample\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"digests\":{\"alpha\":\"sample\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"product_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"waiting\",\"tests\":[{\"name\":\"sample\",\"state\":\"passed\"}]},\"issues\":[\"sample\"],\"items\":[{\"id\":\"sample\",\"key\":\"sample\",\"kind\":\"entity\",\"title\":\"sample\"}],\"log_sections\":[{\"line\":2147483647,\"lines\":-123456789,\"step\":\"image\"}]}"
        );
        await mock.Client.Yggdrasil.Builds.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Capture()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"findings\":-2147483648,\"mode\":\"screens\",\"not_captured\":-2147483648,\"renders\":2147483647,\"requested_at\":\"2024-03-15T10:30:45.123+02:00\",\"screens\":-2147483648,\"status\":\"failed\"}"
        );
        await mock.Client.Yggdrasil.Builds.CaptureAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/capture",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveLog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"build_id\":\"00000000-0000-0000-0000-000000000000\",\"from\":123456789,\"lines\":[\"sample\"],\"sections\":[{\"line\":-2147483648,\"lines\":-2147483648,\"step\":\"image\"}],\"to\":-2147483648,\"total\":2147483647}"
        );
        await mock.Client.Yggdrasil.Builds.RetrieveLogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/log",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveRender()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await using var body = await mock.Client.Yggdrasil.Builds.RetrieveRenderAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "screen",
            "state",
            "file"
        );
        Assert.Equal("sample", System.Text.Encoding.UTF8.GetString(await body.ReadAsBytesAsync()));
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/renders/screen/state/file",
            },
            mock.Requests
        );
    }
}
