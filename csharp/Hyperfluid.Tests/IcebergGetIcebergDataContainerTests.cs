// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergGetIcebergDataContainerTests
{
    [Fact]
    public async Task RetrieveDataContainerIceberg()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"s3_bucket\":\"sample\"}"
        );
        await mock.Client.IcebergGetIcebergDataContainer.RetrieveDataContainerIcebergAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6" },
            mock.Requests
        );
    }
}
