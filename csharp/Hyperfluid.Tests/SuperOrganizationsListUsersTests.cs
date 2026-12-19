// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SuperOrganizationsListUsersTests
{
    [Fact]
    public async Task ListOrganizationUsers()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"email\":\"alice@example.com\",\"first_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_name\":\"sample\",\"group_count\":2147483647,\"group_names\":[\"sample\"],\"roles\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_system\":true,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"scoped_roles\":[{\"environment_count\":-2147483648,\"environment_names\":[\"sample\"],\"role_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"role_name\":\"sample\"}]}]"
        );
        await mock.Client.SuperOrganizationsListUsers.ListOrganizationUsersAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users" }, mock.Requests);
    }
}
