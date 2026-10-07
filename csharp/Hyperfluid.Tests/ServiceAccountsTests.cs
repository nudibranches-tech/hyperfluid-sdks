// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ServiceAccountsTests
{
    [Fact]
    public async Task CreateCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"iam_sa_client_id\":\"sample\",\"iam_sa_credentials_path\":\"sample\",\"iam_sa_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"public_client\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.ServiceAccounts.CreateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateServiceAccountCrdRequestBody>(
                "{\"client_id\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}"
        );
        await mock.Client.ServiceAccounts.RetrieveCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id"
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}"
        );
        await mock.Client.ServiceAccounts.UpdateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateServiceAccountCrdRequestBody>(
                "{\"enabled\":true,\"public_client\":false,\"redirect_uris\":[\"sample\"],\"web_origins\":[\"sample\"]}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ServiceAccounts.DeleteCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RotateSecretCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}"
        );
        await mock.Client.ServiceAccounts.RotateSecretCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id"
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id/rotate-secret",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListAttributes()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"attributes\":[\"sample\"]}");
        await mock.Client.ServiceAccounts.ListAttributesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateAttributes()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ServiceAccounts.UpdateAttributesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetServiceAccountAttributesRequest>(
                "{\"attributes\":[\"sample\"]}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateAttribute()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ServiceAccounts.CreateAttributeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AddServiceAccountAttributeRequest>(
                "{\"attribute\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteAttribute()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ServiceAccounts.DeleteAttributeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "attribute"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"service_accounts\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"iam_sa_client_id\":\"sample\",\"iam_sa_credentials_path\":\"sample\",\"iam_sa_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"public_client\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.ServiceAccounts.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts" }, mock.Requests);
    }

    [Fact]
    public async Task Download()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_url\":\"sample\",\"auth_uri\":\"sample\",\"client_id\":\"sample\",\"client_secret\":\"sample\",\"issuer\":\"sample\",\"org\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"token_uri\":\"sample\"}"
        );
        await mock.Client.ServiceAccounts.DownloadAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/download",
            },
            mock.Requests
        );
    }
}
