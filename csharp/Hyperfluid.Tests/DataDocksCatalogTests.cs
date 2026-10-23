// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DataDocksCatalogTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"catalogs\":[{\"catalog_name\":\"sample\",\"schemas\":[{\"schema_name\":\"sample\",\"tables\":[{\"catalog_name\":\"sample\",\"columns\":[{\"data_type\":\"Timestamp\",\"name\":\"sample\"}],\"schema_name\":\"sample\",\"table_name\":\"sample\"}]}]}]}"
        );
        await mock.Client.DataDocks.Catalog.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog" }, mock.Requests);
    }

    [Fact]
    public async Task Refresh()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DataDocks.Catalog.RefreshAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog/refresh" },
            mock.Requests
        );
    }
}
