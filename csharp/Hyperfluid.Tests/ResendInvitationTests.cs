// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ResendInvitationTests
{
    [Fact]
    public async Task ResendOrganizationInvitation()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ResendInvitation.ResendOrganizationInvitationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/resend",
            },
            mock.Requests
        );
    }
}
