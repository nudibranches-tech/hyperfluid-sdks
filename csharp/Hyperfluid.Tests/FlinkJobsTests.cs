// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FlinkJobsTests
{
    [Fact]
    public async Task RetrieveFlinkDeploymentJob()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"job_id\":\"sample\",\"name\":\"sample\",\"state\":\"sample\",\"tasks\":{\"canceled\":9007199254740993,\"failed\":9007199254740993,\"finished\":9007199254740993,\"running\":9007199254740993,\"total\":9007199254740993}}"
        );
        await mock.Client.FlinkJobs.RetrieveFlinkDeploymentJobAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job" }, mock.Requests);
    }

    [Fact]
    public async Task ListFlinkDeploymentJobCheckpoints()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"counts\":{\"completed\":-9007199254740993,\"failed\":-9007199254740993,\"in_progress\":9007199254740993,\"restored\":9007199254740993,\"total\":-9007199254740993},\"history\":[{\"id\":-9007199254740993,\"is_savepoint\":true,\"status\":\"sample\"}]}"
        );
        await mock.Client.FlinkJobs.ListFlinkDeploymentJobCheckpointsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/checkpoints" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveFlinkDeploymentJobGraph()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"edges\":[{\"ship_strategy\":\"sample\",\"source\":\"sample\",\"target\":\"sample\"}],\"vertices\":[{\"id\":\"sample\",\"name\":\"sample\",\"parallelism\":9007199254740993,\"records_in\":9007199254740993,\"records_out\":9007199254740993,\"status\":\"sample\"}]}"
        );
        await mock.Client.FlinkJobs.RetrieveFlinkDeploymentJobGraphAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/graph" },
            mock.Requests
        );
    }
}
