// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class GetInvitationAccessTests
{
    [Fact]
    public async Task RetrieveOrganizationInvitationAccess()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"assignments\":[{\"by_platform\":false,\"from_legacy\":true,\"role_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"role_name\":\"sample\",\"scope\":{\"environments\":[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"slug\":\"sample\"}],\"type\":\"organization\"}}],\"groups\":[{\"by_platform\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\"}],\"mode\":\"legacy\"}"
        );
        await mock.Client.GetInvitationAccess.RetrieveOrganizationInvitationAccessAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access",
            },
            mock.Requests
        );
    }
}
