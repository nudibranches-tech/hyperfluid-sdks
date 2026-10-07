// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class NewsletterTests
{
    [Fact]
    public async Task RetrieveUnsubscribe()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Newsletter.RetrieveUnsubscribeAsync("token");
        Assert.Equal(new[] { "GET /api/v1/newsletter/unsubscribe/token" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateUnsubscribe()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Newsletter.UpdateUnsubscribeAsync("token");
        Assert.Equal(new[] { "POST /api/v1/newsletter/unsubscribe/token" }, mock.Requests);
    }
}
