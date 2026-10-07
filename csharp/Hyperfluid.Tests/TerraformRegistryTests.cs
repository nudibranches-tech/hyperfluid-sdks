// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class TerraformRegistryTests
{
    [Fact]
    public async Task ListProviderVersions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"versions\":[{\"platforms\":[{\"arch\":\"sample\",\"os\":\"sample\"}],\"protocols\":[\"sample\"],\"version\":\"sample\"}]}"
        );
        await mock.Client.TerraformRegistry.ListProviderVersionsAsync("namespace", "provider_type");
        Assert.Equal(new[] { "GET /v1/providers/namespace/provider_type/versions" }, mock.Requests);
    }
}
