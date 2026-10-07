// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SuperCatalogExposureHandlersTests
{
    [Fact]
    public async Task RetrieveDataDockCatalogExposure()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"exposed_tables\":-2147483648,\"exposure_mode\":\"all\",\"tables\":[{\"column_count\":123456789,\"exposed\":false,\"schema_name\":\"sample\",\"table_name\":\"sample\"}],\"total_tables\":123456789}"
        );
        await mock.Client.SuperCatalogExposureHandlers.RetrieveDataDockCatalogExposureAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "catalog_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDataDockCatalogExposure()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.SuperCatalogExposureHandlers.UpdateDataDockCatalogExposureAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "catalog_name",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateCatalogExposureRequestBody>(
                "{\"exposure_mode\":\"selected\"}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure" },
            mock.Requests
        );
    }
}
