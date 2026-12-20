// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AuthorizationTests
{
    [Fact]
    public async Task CheckAccess()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"ontology:delete\",\"allowed\":true,\"resource_id\":\"sample\"}]"
        );
        await mock.Client.Authorization.CheckAccessAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AccessCheckRequestBody>(
                "{\"checks\":[{\"action\":\"managed_postgresql_backup:delete\"}]}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/check" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationGrant()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteOrganizationGrantAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationGroups()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}]"
        );
        await mock.Client.Authorization.ListOrganizationGroupsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups" }, mock.Requests);
    }

    [Fact]
    public async Task CreateOrganizationGroup()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}"
        );
        await mock.Client.Authorization.CreateOrganizationGroupAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateGroupRequestBody>("{\"name\":\"sample\"}")
        );
        Assert.Equal(new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveOrganizationGroup()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}"
        );
        await mock.Client.Authorization.RetrieveOrganizationGroupAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationGroup()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}"
        );
        await mock.Client.Authorization.UpdateOrganizationGroupAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateGroupRequestBody>("{\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationGroup()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteOrganizationGroupAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationGroupGrants()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListOrganizationGroupGrantsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationGroupGrant()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}"
        );
        await mock.Client.Authorization.CreateOrganizationGroupGrantAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateGrantRequestBody>(
                "{\"permission_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationGroupMembers()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_name\":\"sample\",\"principal_type\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListOrganizationGroupMembersAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationGroupMember()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.CreateOrganizationGroupMemberAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AddGroupMemberRequestBody>(
                "{\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationGroupMember()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteOrganizationGroupMemberAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "principal_type",
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationGroupRole()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.UpdateOrganizationGroupRoleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationGroupRole()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteOrganizationGroupRoleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationOrganizationPolicies()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requirements\":[{\"kind\":\"principal_attribute_equals\",\"key\":\"sample\",\"value\":\"sample\"}],\"resource_id\":\"sample\",\"resource_type\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListOrganizationOrganizationPoliciesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationOrganizationPolicy()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"action\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requirements\":[{\"kind\":\"principal_attribute_equals\",\"key\":\"sample\",\"value\":\"sample\"}],\"resource_id\":\"sample\",\"resource_type\":\"sample\"}"
        );
        await mock.Client.Authorization.CreateOrganizationOrganizationPolicyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateOrganizationPolicyRequestBody>(
                "{\"action\":\"sample\",\"resource_id\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationOrganizationPolicy()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteOrganizationOrganizationPolicyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationPrincipalGroups()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}]"
        );
        await mock.Client.Authorization.ListOrganizationPrincipalGroupsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "principal_type",
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationPrincipalResolvedAccess()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"conditional\":false,\"effect\":\"sample\",\"permission_key\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListOrganizationPrincipalResolvedAccessAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "principal_type",
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/resolved-access",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task PreviewRoleChange()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"becomes_sensitive\":false,\"holders\":{\"groups\":-123456789,\"service_accounts\":-123456789,\"users\":-123456789,\"via_requests\":123456789},\"lose_elsewhere_held\":-2147483648,\"needs_request\":true,\"open_requests_reclassified\":-2147483648}"
        );
        await mock.Client.Authorization.PreviewRoleChangeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/change-preview",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationServiceAccountGrants()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListOrganizationServiceAccountGrantsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationServiceAccountGrant()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}"
        );
        await mock.Client.Authorization.CreateOrganizationServiceAccountGrantAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateGrantRequestBody>(
                "{\"permission_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationServiceAccountRole()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.UpdateOrganizationServiceAccountRoleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationServiceAccountRole()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteOrganizationServiceAccountRoleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationUserGrants()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListOrganizationUserGrantsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationUserGrant()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}"
        );
        await mock.Client.Authorization.CreateOrganizationUserGrantAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateGrantRequestBody>(
                "{\"permission_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationUserRoleBindings()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"role_id\":\"00000000-0000-0000-0000-000000000000\",\"role_is_system\":true,\"role_name\":\"sample\",\"scope\":{\"type\":\"organization\"},\"source\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListOrganizationUserRoleBindingsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/role-bindings",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationUserRoles()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":false,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.Authorization.ListOrganizationUserRolesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationUserRole()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.UpdateOrganizationUserRoleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationUserRole()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteOrganizationUserRoleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListPermissions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key\":\"sample\",\"resource_type\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListPermissionsAsync();
        Assert.Equal(new[] { "GET /api/v1/permissions" }, mock.Requests);
    }

    [Fact]
    public async Task ListResourceFamilies()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"family\":\"sample\"}]");
        await mock.Client.Authorization.ListResourceFamiliesAsync();
        Assert.Equal(new[] { "GET /api/v1/resource-families" }, mock.Requests);
    }

    [Fact]
    public async Task CreateRole()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":false,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Authorization.CreateRoleAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateRoleRequestBody>(
                "{\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/roles" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveRole()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":false,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Authorization.RetrieveRoleAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateRole()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":false,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Authorization.UpdateRoleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateRoleRequestBody>("{\"name\":\"sample\"}")
        );
        Assert.Equal(new[] { "PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteRole()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteRoleAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task ListRolePermissions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key\":\"sample\",\"resource_type\":\"sample\"}]"
        );
        await mock.Client.Authorization.ListRolePermissionsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateRolePermissions()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.UpdateRolePermissionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetRolePermissionsRequestBody>(
                "{\"permission_ids\":[\"00000000-0000-0000-0000-000000000000\"]}"
            )
        );
        Assert.Equal(new[] { "PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateRolePermission()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.UpdateRolePermissionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteRolePermission()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Authorization.DeleteRolePermissionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
