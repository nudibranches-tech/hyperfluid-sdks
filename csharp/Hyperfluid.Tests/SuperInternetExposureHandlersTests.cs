// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SuperInternetExposureHandlersTests
{
    [Fact]
    public async Task RetrieveDataDockInternetExposure()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"desired_exposed\":false,\"state\":\"exposed\"}");
        await mock.Client.SuperInternetExposureHandlers.RetrieveDataDockInternetExposureAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDataDockInternetExposure()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.SuperInternetExposureHandlers.UpdateDataDockInternetExposureAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateDataDockInternetExposureRequestBody>(
                "{\"expose_to_internet\":false}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure" },
            mock.Requests
        );
    }
}
