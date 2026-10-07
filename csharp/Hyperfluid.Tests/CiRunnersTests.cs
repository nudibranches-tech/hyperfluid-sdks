// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CiRunnersTests
{
    [Fact]
    public async Task ListRunnerFlavors()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"custom_bounds\":{\"cpu_max\":\"sample\",\"cpu_min\":\"sample\",\"disk_max\":\"sample\",\"disk_min\":\"sample\",\"memory_max\":\"sample\",\"memory_min\":\"sample\"},\"default_flavor\":\"c2\",\"flavors\":[{\"flavor\":\"c2\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"}}]}"
        );
        await mock.Client.CiRunners.ListRunnerFlavorsAsync();
        Assert.Equal(new[] { "GET /api/v1/ci/runner-flavors" }, mock.Requests);
    }
}
