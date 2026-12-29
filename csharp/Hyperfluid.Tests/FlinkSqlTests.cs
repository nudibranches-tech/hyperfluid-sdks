// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FlinkSqlTests
{
    [Fact]
    public async Task ListFlinkDeploymentSqlCatalogs()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"catalogs\":[\"sample\"]}");
        await mock.Client.FlinkSql.ListFlinkDeploymentSqlCatalogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/catalogs" },
            mock.Requests
        );
    }

    [Fact]
    public async Task SqlDeployFlinkDeployment()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"mode\":\"application\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"ram_mib\":-9007199254740993,\"spec\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"vcpu_millis\":-9007199254740993}"
        );
        await mock.Client.FlinkSql.SqlDeployFlinkDeploymentAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DeployFlinkSqlJobRequest>(
                "{\"name\":\"sample\",\"parallelism\":123456789,\"statement\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/deploy" },
            mock.Requests
        );
    }
}
