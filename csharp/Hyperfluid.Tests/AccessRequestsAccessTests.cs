// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AccessRequestsAccessTests
{
    [Fact]
    public async Task ListInventory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"counts\":{\"changed_without_request\":-123456789,\"direct_outside_groups\":-2147483648,\"ending_in_7_days\":2147483647,\"roles_changed_since_request\":2147483647,\"sensitive_holders\":-2147483648},\"lines\":[{\"can_relinquish\":false,\"can_renew\":false,\"origin\":{\"kind\":\"request\",\"decided_by_platform\":false,\"request_id\":\"00000000-0000-0000-0000-000000000000\"},\"principal\":{\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"principal_type\":\"sample\"},\"through\":\"role_binding\"}],\"people\":123456789,\"service_accounts\":-2147483648,\"total\":2147483647}"
        );
        await mock.Client.AccessRequests.Access.ListInventoryAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/inventory" },
            mock.Requests
        );
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"can_relinquish\":false,\"can_renew\":true,\"origin\":{\"kind\":\"request\",\"decided_by_platform\":true,\"request_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"principal\":{\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"},\"through\":\"group\"}]"
        );
        await mock.Client.AccessRequests.Access.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/me/access" },
            mock.Requests
        );
    }
}
