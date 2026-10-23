// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ManagedPostgreSqLsHarborsManagedPostgresqlsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":2147483647,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ready_instances\":-2147483648,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":\"sample\"}]"
        );
        await mock.Client.ManagedPostgreSqLs.Harbors.ManagedPostgresqls.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":2147483647,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ready_instances\":-2147483648,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":\"sample\"}"
        );
        await mock.Client.ManagedPostgreSqLs.Harbors.ManagedPostgresqls.CreateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateManagedPostgresqlCrdRequestBody>(
                "{\"database_name\":\"sample\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/crd",
            },
            mock.Requests
        );
    }
}
