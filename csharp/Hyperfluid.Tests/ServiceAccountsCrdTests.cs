// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ServiceAccountsCrdTests
{
    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"iam_sa_client_id\":\"sample\",\"iam_sa_credentials_path\":\"sample\",\"iam_sa_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"public_client\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.ServiceAccounts.Crd.CreateAsync(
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
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}"
        );
        await mock.Client.ServiceAccounts.Crd.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id"
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}"
        );
        await mock.Client.ServiceAccounts.Crd.UpdateAsync(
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
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ServiceAccounts.Crd.DeleteAsync(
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
    public async Task RotateSecret()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}"
        );
        await mock.Client.ServiceAccounts.Crd.RotateSecretAsync(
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
}
