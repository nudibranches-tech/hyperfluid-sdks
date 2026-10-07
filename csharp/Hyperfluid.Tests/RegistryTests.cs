// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RegistryTests
{
    [Fact]
    public async Task RetrieveToken()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access_token\":\"sample\",\"expires_in\":9007199254740993,\"issued_at\":\"sample\",\"token\":\"sample\"}"
        );
        await mock.Client.Registry.RetrieveTokenAsync();
        Assert.Equal(new[] { "GET /registry/token" }, mock.Requests);
    }
}
