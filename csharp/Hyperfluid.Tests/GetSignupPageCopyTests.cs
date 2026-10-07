// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class GetSignupPageCopyTests
{
    [Fact]
    public async Task RetrieveSignupPageCopy()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bundles\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"locale\":\"sample\"}"
        );
        await mock.Client.GetSignupPageCopy.RetrieveSignupPageCopyAsync("locale");
        Assert.Equal(new[] { "GET /api/v1/signup-page-copy/locale" }, mock.Requests);
    }
}
