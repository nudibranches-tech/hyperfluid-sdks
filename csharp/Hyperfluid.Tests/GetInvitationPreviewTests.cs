// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class GetInvitationPreviewTests
{
    [Fact]
    public async Task PreviewInvitation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"email\":\"alice@example.com\",\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"inviter_name\":\"sample\",\"is_accepted\":false,\"is_declined\":true,\"is_expired\":false,\"organization_name\":\"sample\",\"organization_slug\":\"sample\"}"
        );
        await mock.Client.GetInvitationPreview.PreviewInvitationAsync("token");
        Assert.Equal(new[] { "GET /api/v1/invitations/token/preview" }, mock.Requests);
    }
}
