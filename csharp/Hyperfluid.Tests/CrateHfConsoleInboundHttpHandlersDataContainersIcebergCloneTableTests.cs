// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableTests
{
    [Fact]
    public async Task TablesCloneDataContainerIceberg()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable.TablesCloneDataContainerIcebergAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CloneIcebergTableRequestBody>(
                "{\"source_schema_name\":\"sample\",\"source_table_name\":\"sample\",\"target_schema_name\":\"sample\",\"target_table_name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/clone" },
            mock.Requests
        );
    }
}
