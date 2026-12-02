// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class HelmConversionRepositoriesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"allow_pull_requests\":true,\"attested_at\":\"2023-12-31T23:59:59.999-05:30\",\"attested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"clone_secret_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"default_ref\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"provider\":\"gitlab\",\"url\":\"sample\"}]"
        );
        await mock.Client.HelmConversion.Repositories.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories",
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
            "{\"allow_pull_requests\":true,\"attested_at\":\"2023-12-31T23:59:59.999-05:30\",\"attested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"clone_secret_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"default_ref\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"provider\":\"gitlab\",\"url\":\"sample\"}"
        );
        await mock.Client.HelmConversion.Repositories.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RegisterHelmConversionRepositoryRequest>(
                "{\"attestation\":false,\"clone_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"default_ref\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.HelmConversion.Repositories.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdatePullRequests()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_pull_requests\":true,\"attested_at\":\"2023-12-31T23:59:59.999-05:30\",\"attested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"clone_secret_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"default_ref\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"provider\":\"gitlab\",\"url\":\"sample\"}"
        );
        await mock.Client.HelmConversion.Repositories.UpdatePullRequestsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.HelmConversionPullRequestsRequest>("{\"allow\":false}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6/pull-requests",
            },
            mock.Requests
        );
    }
}
