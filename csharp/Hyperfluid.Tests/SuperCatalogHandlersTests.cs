// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SuperCatalogHandlersTests
{
    [Fact]
    public async Task ListDataDockCatalogs()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"kind\":\"sample\",\"name\":\"sample\"}]");
        await mock.Client.SuperCatalogHandlers.ListDataDockCatalogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs" }, mock.Requests);
    }

    [Fact]
    public async Task CreateDataDockCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"catalog_name\":\"sample\",\"data_dock_slug\":\"sample\"}"
        );
        await mock.Client.SuperCatalogHandlers.CreateDataDockCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateDataDockCatalogRequest>(
                "{\"kind\":\"Tpcds\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteDataDockCatalog()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.SuperCatalogHandlers.DeleteDataDockCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "catalog_name"
        );
        Assert.Equal(
            new[] { "DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDataDockCatalog()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"kind\":\"sample\",\"name\":\"sample\"}");
        await mock.Client.SuperCatalogHandlers.UpdateDataDockCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "catalog_name",
            PerseidMock.Decode<global::Hyperfluid.Models.PatchDataDockCatalogRequest>("{}")
        );
        Assert.Equal(
            new[] { "PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name" },
            mock.Requests
        );
    }
}
