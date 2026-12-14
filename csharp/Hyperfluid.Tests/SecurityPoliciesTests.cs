// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SecurityPoliciesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"policies\":[{\"policy\":\"dev_workstations_service_link_consumer\",\"value\":{\"type\":\"bool\",\"value\":true}}]}"
        );
        await mock.Client.SecurityPolicies.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies" },
            mock.Requests
        );
    }
}
