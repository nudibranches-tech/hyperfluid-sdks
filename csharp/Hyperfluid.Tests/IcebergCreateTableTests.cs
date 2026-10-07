// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergCreateTableTests
{
    [Fact]
    public async Task CreateDataContainerIcebergTable()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"creator_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ddl_statement\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"schema_id\":\"00000000-0000-0000-0000-000000000000\",\"table_name\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.IcebergCreateTable.CreateDataContainerIcebergTableAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateIcebergTableMetadataRequest>(
                "{\"description\":\"sample\",\"schema_id\":\"00000000-0000-0000-0000-000000000000\",\"table_name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables" },
            mock.Requests
        );
    }
}
