// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergGetTableColumnsTests
{
    [Fact]
    public async Task ListDataContainerIcebergSchemaTableColumns()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"data_type\":\"sample\",\"name\":\"sample\",\"nullable\":true}]"
        );
        await mock.Client.IcebergGetTableColumns.ListDataContainerIcebergSchemaTableColumnsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "schema_name",
            "table_name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/schema_name/tables/table_name/columns",
            },
            mock.Requests
        );
    }
}
