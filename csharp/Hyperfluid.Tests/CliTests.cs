// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CliTests
{
    [Fact]
    public async Task RetrieveVersion()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"version\":\"sample\"}");
        await mock.Client.Cli.RetrieveVersionAsync();
        Assert.Equal(new[] { "GET /api/v1/cli/version" }, mock.Requests);
    }
}
