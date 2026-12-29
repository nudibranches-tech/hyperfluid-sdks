// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FlinkSavepointsTests
{
    [Fact]
    public async Task RestoreFlinkDeployment()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"mode\":\"application\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"ram_mib\":-9007199254740993,\"spec\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"vcpu_millis\":-9007199254740993}"
        );
        await mock.Client.FlinkSavepoints.RestoreFlinkDeploymentAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RestoreFlinkHfDeploymentRequest>(
                "{\"savepoint_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListFlinkDeploymentSavepoints()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deployment_name\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"trigger\":\"upgrade\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.FlinkSavepoints.ListFlinkDeploymentSavepointsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/savepoints" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateFlinkDeploymentSavepoint()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"deployment_name\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"trigger\":\"manual\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.FlinkSavepoints.CreateFlinkDeploymentSavepointAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TriggerFlinkHfSavepointRequest>("{}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/savepoints" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.FlinkSavepoints.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/flink-savepoints/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }
}
