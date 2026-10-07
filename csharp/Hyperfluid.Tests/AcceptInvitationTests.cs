// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AcceptInvitationTests
{
    [Fact]
    public async Task AcceptInvitation()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AcceptInvitation.AcceptInvitationAsync(
            "token",
            PerseidMock.Decode<global::Hyperfluid.Models.AcceptInvitationBody>("{}")
        );
        Assert.Equal(new[] { "POST /api/v1/invitations/token/accept" }, mock.Requests);
    }
}
