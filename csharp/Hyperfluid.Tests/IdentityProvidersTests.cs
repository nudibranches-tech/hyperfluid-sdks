// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IdentityProvidersTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"providers\":[{\"alias\":\"sample\",\"display_name\":\"sample\",\"enabled\":true,\"kind\":\"saml\",\"managed_by_platform\":true,\"suspended_by_platform\":false}],\"sign_in_enforced_by_platform\":true}"
        );
        await mock.Client.IdentityProviders.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"alias\":\"sample\",\"display_name\":\"sample\",\"enabled\":true,\"kind\":\"saml\",\"managed_by_platform\":true,\"suspended_by_platform\":false}"
        );
        await mock.Client.IdentityProviders.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateIdentityProviderRequest>(
                "{\"alias\":\"sample\",\"display_name\":\"sample\",\"kind\":\"oidc\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers" },
            mock.Requests
        );
    }

    [Fact]
    public async Task SamlMetadata()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"signing_certificates\":[\"sample\"]}");
        await mock.Client.IdentityProviders.SamlMetadataAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ImportSamlMetadataRequest>("{\"metadata_xml\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/saml-metadata",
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
            "{\"alias\":\"sample\",\"display_name\":\"sample\",\"enabled\":true,\"kind\":\"saml\",\"managed_by_platform\":true,\"suspended_by_platform\":false}"
        );
        await mock.Client.IdentityProviders.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "alias");
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"alias\":\"sample\",\"display_name\":\"sample\",\"enabled\":true,\"kind\":\"saml\",\"managed_by_platform\":true,\"suspended_by_platform\":false}"
        );
        await mock.Client.IdentityProviders.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "alias",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateIdentityProviderRequest>("{\"display_name\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.IdentityProviders.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "alias");
        Assert.Equal(
            new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias" },
            mock.Requests
        );
    }
}
