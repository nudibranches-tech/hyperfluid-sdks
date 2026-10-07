// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergGetTablesTests
{
    [Fact]
    public async Task ListDataContainerIcebergTables()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"annotations\":{\"alpha\":\"sample\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ddl_statement\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"medallion_tier\":\"sample\",\"schema_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"schema_name\":\"sample\",\"source\":\"crd\",\"table_name\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.IcebergGetTables.ListDataContainerIcebergTablesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables" },
            mock.Requests
        );
    }
}
