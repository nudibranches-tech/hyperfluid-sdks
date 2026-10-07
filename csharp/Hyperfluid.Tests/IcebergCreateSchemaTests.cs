// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergCreateSchemaTests
{
    [Fact]
    public async Task CreateDataContainerIcebergSchema()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cdc_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"creator_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"location\":\"sample\",\"medallion_tier\":\"sample\",\"schema_name\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.IcebergCreateSchema.CreateDataContainerIcebergSchemaAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateMedallionSchemaRequest>("{\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas" },
            mock.Requests
        );
    }
}
