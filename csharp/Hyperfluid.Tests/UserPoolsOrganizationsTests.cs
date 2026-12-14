// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class UserPoolsOrganizationsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":false}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":true,\"sso_required\":true},\"slug\":\"sample\"}],\"total\":9007199254740993}"
        );
        await mock.Client.UserPools.Organizations.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}"
        );
        await mock.Client.UserPools.Organizations.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            PerseidMock.Decode<global::Hyperfluid.Models.OrganizationCreate>(
                "{\"name\":\"sample\",\"slug\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}"
        );
        await mock.Client.UserPools.Organizations.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.UserPools.Organizations.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}"
        );
        await mock.Client.UserPools.Organizations.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            PerseidMock.Decode<global::Hyperfluid.Models.CustomerOrganizationUpdate>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateConnection()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}"
        );
        await mock.Client.UserPools.Organizations.UpdateConnectionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            PerseidMock.Decode<global::Hyperfluid.Models.OrganizationConnectionSpec>(
                "{\"client_id\":\"sample\",\"client_secret\":\"sample\",\"display_name\":\"sample\",\"preset\":\"Microsoft\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteConnection()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}"
        );
        await mock.Client.UserPools.Organizations.DeleteConnectionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task VerifyDomain()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}"
        );
        await mock.Client.UserPools.Organizations.VerifyDomainAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pool_name",
            "org_id",
            "domain"
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/domains/domain/verify",
            },
            mock.Requests
        );
    }
}
