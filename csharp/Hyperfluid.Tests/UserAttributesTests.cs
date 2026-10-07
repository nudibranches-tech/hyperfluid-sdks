// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class UserAttributesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"users\":[{\"attributes\":[\"sample\"],\"user_id\":\"00000000-0000-0000-0000-000000000000\"}]}"
        );
        await mock.Client.UserAttributes.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-attributes" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationUserAttributes()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"attributes\":[\"sample\"]}");
        await mock.Client.UserAttributes.ListOrganizationUserAttributesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationUserAttributes()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.UserAttributes.UpdateOrganizationUserAttributesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetUserAttributesRequest>("{\"attributes\":[\"sample\"]}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationUserAttribute()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.UserAttributes.CreateOrganizationUserAttributeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AddUserAttributeRequest>("{\"attribute\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationUserAttribute()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.UserAttributes.DeleteOrganizationUserAttributeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "attribute"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute",
            },
            mock.Requests
        );
    }
}
