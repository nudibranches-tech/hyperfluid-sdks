// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class HandlersTests
{
    [Fact]
    public async Task DeleteDataContainer()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Handlers.DeleteDataContainerAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task CreateOrganizationUser()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"email\":\"alice@example.com\",\"first_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_name\":\"sample\"}"
        );
        await mock.Client.Handlers.CreateOrganizationUserAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AddUser>("{\"email\":\"alice@example.com\"}")
        );
        Assert.Equal(new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteOrganizationUser()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Handlers.DeleteOrganizationUserAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateUser()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"email\":\"alice@example.com\",\"first_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_name\":\"sample\"}"
        );
        await mock.Client.Handlers.CreateUserAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateUser>(
                "{\"email\":\"alice@example.com\",\"first_name\":\"sample\",\"last_name\":\"sample\",\"oauth_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/users" }, mock.Requests);
    }
}
