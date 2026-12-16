// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilProductsStyleTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"theme_modified\":true}");
        await mock.Client.Yggdrasil.Products.Style.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/style",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Apply()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"change\":{\"id\":\"00000000-0000-0000-0000-000000000000\",\"number\":-123456789},\"created\":false,\"ui_upgraded\":true,\"version\":-2147483648}"
        );
        await mock.Client.Yggdrasil.Products.Style.ApplyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ApplyStyle>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/style/apply",
            },
            mock.Requests
        );
    }
}
