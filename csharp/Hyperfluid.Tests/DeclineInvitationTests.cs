// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DeclineInvitationTests
{
    [Fact]
    public async Task DeclineInvitation()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DeclineInvitation.DeclineInvitationAsync("token");
        Assert.Equal(new[] { "POST /api/v1/invitations/token/decline" }, mock.Requests);
    }
}
