// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CreateInvitationLinkTests
{
    [Fact]
    public async Task CreateInvitationLink()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"invite_url\":\"sample\"}"
        );
        await mock.Client.CreateInvitationLink.CreateInvitationLinkAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/link",
            },
            mock.Requests
        );
    }
}
