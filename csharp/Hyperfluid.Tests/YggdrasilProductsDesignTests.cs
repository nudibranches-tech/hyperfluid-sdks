// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilProductsDesignTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"checks\":[{\"check\":\"sample\",\"findings\":-123456789,\"ran\":false}],\"features\":[{\"name\":\"sample\"}],\"issues\":[\"sample\"],\"languages\":[\"sample\"],\"roles\":[{\"id\":\"sample\",\"name\":\"sample\"}],\"screens\":[{\"components\":[{\"marker\":\"sample\",\"name\":\"sample\",\"origin\":\"custom\"}],\"failed\":-123456789,\"findings\":2147483647,\"id\":\"sample\",\"journeys\":[{\"journey\":\"sample\",\"step\":-2147483648,\"title\":\"sample\"}],\"key\":\"sample\",\"purpose\":\"sample\",\"roles\":[\"sample\"],\"serves\":[\"sample\"],\"states\":[{\"findings\":[{\"check\":\"sample\",\"message\":\"sample\",\"width\":123456789}],\"renders\":[{\"width\":2147483647}],\"state\":\"sample\"}],\"title\":\"sample\",\"widths\":[-2147483648]}],\"source\":{\"commit_sha\":\"sample\",\"places\":[\"preview\"],\"version\":2147483647},\"sources\":[{\"places\":[\"staging\"],\"version\":-2147483648}],\"translations\":[{\"language\":\"sample\",\"screens\":[\"sample\"]}]}"
        );
        await mock.Client.Yggdrasil.Products.Design.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Upgrade()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"change\":{\"id\":\"00000000-0000-0000-0000-000000000000\",\"number\":-2147483648},\"from\":\"sample\",\"run_id\":\"00000000-0000-0000-0000-000000000000\",\"to\":\"sample\"}"
        );
        await mock.Client.Yggdrasil.Products.Design.UpgradeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DesignUpgradeRequest>("{\"target\":\"template\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design/upgrade",
            },
            mock.Requests
        );
    }
}
