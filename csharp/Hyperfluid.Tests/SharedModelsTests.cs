// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SharedModelsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"cpu\":\"sample\",\"gpu\":-2147483648,\"kind\":\"sample\",\"memory\":\"sample\",\"model_type\":\"sample\",\"name\":\"sample\",\"phase\":\"sample\",\"runtime\":\"sample\"}]"
        );
        await mock.Client.SharedModels.ListAsync();
        Assert.Equal(new[] { "GET /api/v1/shared-models" }, mock.Requests);
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cpu\":\"sample\",\"gpu\":-2147483648,\"kind\":\"sample\",\"memory\":\"sample\",\"model_type\":\"sample\",\"name\":\"sample\",\"phase\":\"sample\",\"runtime\":\"sample\"}"
        );
        await mock.Client.SharedModels.RetrieveAsync("name");
        Assert.Equal(new[] { "GET /api/v1/shared-models/name" }, mock.Requests);
    }
}
