// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AccessRequestsTests
{
    [Fact]
    public async Task ListOrganizationServiceAccountAccess()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"can_act_as\":[{\"display\":\"sample\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"}],\"hidden_lines\":123456789,\"lines\":[{\"can_relinquish\":true,\"can_renew\":false,\"origin\":{\"kind\":\"request\",\"decided_by_platform\":true,\"request_id\":\"00000000-0000-0000-0000-000000000000\"},\"principal\":{\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"},\"through\":\"group\"}]}"
        );
        await mock.Client.AccessRequests.ListOrganizationServiceAccountAccessAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/access",
            },
            mock.Requests
        );
    }
}
