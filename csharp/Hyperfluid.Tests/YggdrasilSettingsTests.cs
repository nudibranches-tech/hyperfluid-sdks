// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilSettingsTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"preset\":\"organisation\"}");
        await mock.Client.Yggdrasil.Settings.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"preset\":\"organisation\"}");
        await mock.Client.Yggdrasil.Settings.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CatalogSettings>("{\"preset\":\"organisation\"}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings",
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
            "[{\"at\":\"2023-12-31T23:59:59.999-05:30\",\"changes\":[{\"field\":\"sample\"}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"recovered\":false}]"
        );
        await mock.Client.Yggdrasil.Settings.ListHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings/history",
            },
            mock.Requests
        );
    }
}
