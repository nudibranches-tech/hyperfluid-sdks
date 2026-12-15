// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilProductsEnvironmentsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}]"
        );
        await mock.Client.Yggdrasil.Products.Environments.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"pin\":{\"action\":\"return\",\"at\":\"2023-12-31T23:59:59.999-05:30\",\"environment\":\"staging\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"release_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}}]"
        );
        await mock.Client.Yggdrasil.Products.Environments.ListHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/history",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateSecret()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Yggdrasil.Products.Environments.UpdateSecretAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "staging",
            "resource_id",
            PerseidMock.Decode<global::Hyperfluid.Models.SetSecretValueRequest>("{\"value\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/secrets/resource_id",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DataDelete()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}"
        );
        await mock.Client.Yggdrasil.Products.Environments.DataDeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "staging",
            PerseidMock.Decode<global::Hyperfluid.Models.ConfirmRequest>("{\"confirm\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/data/delete",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Decommission()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}"
        );
        await mock.Client.Yggdrasil.Products.Environments.DecommissionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "staging",
            PerseidMock.Decode<global::Hyperfluid.Models.ConfirmRequest>("{\"confirm\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/decommission",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Pin()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}"
        );
        await mock.Client.Yggdrasil.Products.Environments.PinAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "staging",
            PerseidMock.Decode<global::Hyperfluid.Models.PinRequest>(
                "{\"release_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/pin",
            },
            mock.Requests
        );
    }
}
