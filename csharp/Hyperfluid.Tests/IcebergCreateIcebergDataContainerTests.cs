// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergCreateIcebergDataContainerTests
{
    [Fact]
    public async Task CreateIcebergDataContainer()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\",\"name\":\"sample\"}"
        );
        await mock.Client.IcebergCreateIcebergDataContainer.CreateIcebergDataContainerAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateIcebergDataContainerRequestBody>(
                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"s3_bucket\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/data-containers/iceberg" }, mock.Requests);
    }
}
