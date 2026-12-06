// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ServiceAccountsTests
{
    [Fact]
    public async Task RetrieveSponsor()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"removed_grants\":-2147483648}");
        await mock.Client.ServiceAccounts.RetrieveSponsorAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/sponsor",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateSponsor()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"removed_grants\":-2147483648}");
        await mock.Client.ServiceAccounts.UpdateSponsorAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetServiceAccountSponsorRequest>(
                "{\"user_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/sponsor",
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
