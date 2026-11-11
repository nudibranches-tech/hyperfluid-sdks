// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ListIdentityProvidersTests
{
    [Fact]
    public async Task ListInvitationIdentityProviders()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"alias\":\"sample\",\"display_name\":\"sample\",\"enforced\":false}]"
        );
        await mock.Client.ListIdentityProviders.ListInvitationIdentityProvidersAsync("token");
        Assert.Equal(new[] { "GET /api/v1/invitations/token/identity-providers" }, mock.Requests);
    }
}
