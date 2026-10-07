// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RedeemInvitationTests
{
    [Fact]
    public async Task RedeemInvitation()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.RedeemInvitation.RedeemInvitationAsync("token");
        Assert.Equal(new[] { "POST /api/v1/invitations/token/redeem" }, mock.Requests);
    }
}
