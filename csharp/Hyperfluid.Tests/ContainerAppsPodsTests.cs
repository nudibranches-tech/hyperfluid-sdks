// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ContainerAppsPodsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"containers\":[\"sample\"],\"image\":\"sample\",\"name\":\"sample\",\"phase\":\"sample\",\"ready\":false,\"restarts\":123456789}]"
        );
        await mock.Client.ContainerApps.Pods.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListLogs()
    {
        using var mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        await using var stream = await mock.Client.ContainerApps.Pods.ListLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pod_name"
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods/pod_name/logs",
            },
            mock.Requests
        );
    }
}
