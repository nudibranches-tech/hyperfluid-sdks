// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class MonitoringHarborsTests
{
    [Fact]
    public async Task RetrieveContainerAppsUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"apps\":[{\"app_id\":\"00000000-0000-0000-0000-000000000000\",\"cpu_allocation_millicores\":-2147483648,\"cpu_millicores\":[{\"ts\":-9007199254740993}],\"instances\":[{\"name\":\"sample\",\"restarts\":-9007199254740993}],\"memory_limit_mib\":-2147483648,\"memory_mib\":[{\"ts\":9007199254740993}],\"restarts\":9007199254740993}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"range\":\"sample\"}"
        );
        await mock.Client.Monitoring.Harbors.RetrieveContainerAppsUsageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/usage",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveVirtualMachinesUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"range\":\"sample\",\"virtual_machines\":[{\"cpu_millicores\":[{\"ts\":9007199254740993}],\"memory_mib\":[{\"ts\":-9007199254740993}],\"name\":\"sample\"}]}"
        );
        await mock.Client.Monitoring.Harbors.RetrieveVirtualMachinesUsageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/usage",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveVolumesUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"volumes\":[{\"name\":\"sample\"}]}"
        );
        await mock.Client.Monitoring.Harbors.RetrieveVolumesUsageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/usage",
            },
            mock.Requests
        );
    }
}
