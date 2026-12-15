// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class UserPoolsOrganizationsMembersTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"connections\":[\"sample\"],\"roles\":[\"sample\"],\"user_id\":\"sample\"}],\"total\":9007199254740993}"
        );
        await mock.Client.UserPools.Organizations.Members.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/members",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.UserPools.Organizations.Members.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            PerseidMock.Decode<global::Hyperfluid.Models.MemberAdd>("{\"user_id\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/members",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.UserPools.Organizations.Members.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            "user_id"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/members/user_id",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateRoles()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.UserPools.Organizations.Members.UpdateRolesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            "user_id",
            PerseidMock.Decode<global::Hyperfluid.Models.MemberRoles>("{\"roles\":[\"sample\"]}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/members/user_id/roles",
            },
            mock.Requests
        );
    }
}
