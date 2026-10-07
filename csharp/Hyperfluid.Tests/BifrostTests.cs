// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class BifrostTests
{
    [Fact]
    public async Task ListFeatures()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"full_text_search_enabled\":false,\"graphql_enabled\":true,\"mcp_enabled\":false,\"openapi_enabled\":true,\"postgresql_enabled\":false,\"vector_search_enabled\":true}"
        );
        await mock.Client.Bifrost.ListFeaturesAsync();
        Assert.Equal(new[] { "GET /api/v1/bifrost/features" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveInfo()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"graphql_url_template\":\"sample\",\"pgwire_endpoint\":\"sample\",\"rest_url\":\"sample\"}"
        );
        await mock.Client.Bifrost.RetrieveInfoAsync();
        Assert.Equal(new[] { "GET /api/v1/bifrost/info" }, mock.Requests);
    }
}
