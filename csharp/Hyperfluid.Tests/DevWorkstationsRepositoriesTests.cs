// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsRepositoriesTests
{
    [Fact]
    public async Task ListDevWorkstationRepositories()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsRepositories.ListDevWorkstationRepositoriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateDevWorkstationRepository()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cloned\":false,\"repository\":{\"dir\":\"sample\",\"is_primary\":true,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}}"
        );
        await mock.Client.DevWorkstationsRepositories.CreateDevWorkstationRepositoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.WorkstationRepositoryInput>("{\"url\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteDevWorkstationRepository()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsRepositories.DeleteDevWorkstationRepositoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
