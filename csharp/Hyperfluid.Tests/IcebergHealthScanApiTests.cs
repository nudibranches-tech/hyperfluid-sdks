// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergHealthScanApiTests
{
    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"scan\":{\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"tables_failed\":2147483647,\"tables_scanned\":-123456789}}"
        );
        await mock.Client.IcebergHealth.Scan.CreateAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveLatest()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"tables_failed\":-123456789,\"tables_scanned\":123456789}"
        );
        await mock.Client.IcebergHealth.Scan.RetrieveLatestAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan/latest" },
            mock.Requests
        );
    }
}
