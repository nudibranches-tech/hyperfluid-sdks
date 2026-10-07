// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RegisterInvitationTests
{
    [Fact]
    public async Task RegisterInvitation()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.RegisterInvitation.RegisterInvitationAsync(
            "token",
            PerseidMock.Decode<global::Hyperfluid.Models.RegisterInvitationRequest>(
                "{\"first_name\":\"sample\",\"last_name\":\"sample\",\"password\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/invitations/token/register" }, mock.Requests);
    }
}
