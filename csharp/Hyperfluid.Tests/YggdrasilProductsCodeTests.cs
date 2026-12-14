// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilProductsCodeTests
{
    [Fact]
    public async Task RetrieveTree()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"files\":[{\"path\":\"sample\",\"size\":-9007199254740993}],\"rev\":\"sample\",\"root\":\"sample\",\"sha\":\"sample\"}"
        );
        await mock.Client.Yggdrasil.Products.Code.RetrieveTreeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/tree",
            },
            mock.Requests
        );
    }
}
