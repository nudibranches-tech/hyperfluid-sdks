// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ManagedPostgreSqLsTests
{
    [Fact]
    public async Task ListOrganizationHarborManagedPostgresqls()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":-123456789,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ready_instances\":-123456789,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"version\":\"sample\"}]"
        );
        await mock.Client.ManagedPostgreSqLs.ListOrganizationHarborManagedPostgresqlsAsync(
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
    public async Task CreateManagedPostgresqlCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":-123456789,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ready_instances\":-123456789,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"version\":\"sample\"}"
        );
        await mock.Client.ManagedPostgreSqLs.CreateManagedPostgresqlCrdAsync(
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

    [Fact]
    public async Task RetrieveOrganizationManagedPostgresql()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":-123456789,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ready_instances\":-123456789,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"version\":\"sample\"}"
        );
        await mock.Client.ManagedPostgreSqLs.RetrieveOrganizationManagedPostgresqlAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationManagedPostgresqlCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"enable_superuser_access\":false,\"engine\":\"sample\",\"expose_to_internet\":false,\"has_backup\":true,\"has_pooler\":false,\"instances\":2147483647,\"storage_size\":\"sample\",\"version\":\"sample\"}"
        );
        await mock.Client.ManagedPostgreSqLs.RetrieveOrganizationManagedPostgresqlCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationManagedPostgresqlCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ManagedPostgreSqLs.DeleteOrganizationManagedPostgresqlCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationManagedPostgresqlCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ManagedPostgreSqLs.UpdateOrganizationManagedPostgresqlCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchManagedPostgresqlCrdRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationManagedPostgresqlLogs()
    {
        using var mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        await using var stream = await mock.Client.ManagedPostgreSqLs.ListOrganizationManagedPostgresqlLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }
}
