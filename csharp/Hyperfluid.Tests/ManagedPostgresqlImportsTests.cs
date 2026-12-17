// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ManagedPostgresqlImportsTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_name\":\"sample\",\"compression\":\"none\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"db_username\":\"sample\",\"file_name\":\"sample\",\"format\":\"tar\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"object_key\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"Restoring\",\"size_bytes\":9007199254740993,\"slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.ManagedPostgresqlImports.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_name\":\"sample\",\"cluster_name\":\"sample\",\"compression\":\"none\",\"conditions\":[{\"message\":\"sample\",\"reason\":\"sample\",\"status\":\"sample\",\"type\":\"sample\"}],\"file_name\":\"sample\",\"format\":\"tar\",\"object_key\":\"sample\",\"size_bytes\":-9007199254740993,\"user_name\":\"sample\"}"
        );
        await mock.Client.ManagedPostgresqlImports.RetrieveCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ManagedPostgresqlImports.DeleteCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"containers\":[{\"container\":\"sample\",\"lines\":[\"sample\"]}]}"
        );
        await mock.Client.ManagedPostgresqlImports.ListLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationManagedPostgresqlImports()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"bucket_name\":\"sample\",\"compression\":\"gzip\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"db_username\":\"sample\",\"file_name\":\"sample\",\"format\":\"plain\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"object_key\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"Deleting\",\"size_bytes\":-9007199254740993,\"slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.ManagedPostgresqlImports.ListOrganizationManagedPostgresqlImportsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ImportsAbortMultipartOrganizationManagedPostgresql()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ManagedPostgresqlImports.ImportsAbortMultipartOrganizationManagedPostgresqlAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AbortManagedPostgresqlImportUploadRequestBody>(
                "{\"bucket_name\":\"sample\",\"object_key\":\"sample\",\"upload_id\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/abort-multipart",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CompleteUpload()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ManagedPostgresqlImports.CompleteUploadAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CompleteManagedPostgresqlImportUploadRequestBody>(
                "{\"bucket_name\":\"sample\",\"object_key\":\"sample\",\"parts\":[{\"e_tag\":\"sample\",\"part_number\":-2147483648}],\"upload_id\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/complete-multipart",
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
            "{\"bucket_name\":\"sample\",\"compression\":\"none\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"db_username\":\"sample\",\"file_name\":\"sample\",\"format\":\"tar\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"object_key\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"Restoring\",\"size_bytes\":9007199254740993,\"slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.ManagedPostgresqlImports.CreateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateManagedPostgresqlImportCrdRequestBody>(
                "{\"bucket_name\":\"sample\",\"format\":\"custom\",\"managed_postgresql_user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_key\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ImportsPrepareUploadOrganizationManagedPostgresql()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_name\":\"sample\",\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"file_name\":\"sample\",\"object_key\":\"sample\",\"upload\":{\"upload_type\":\"simple\",\"upload_url\":\"sample\"}}"
        );
        await mock.Client.ManagedPostgresqlImports.ImportsPrepareUploadOrganizationManagedPostgresqlAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PrepareManagedPostgresqlImportUploadRequestBody>(
                "{\"bucket_name\":\"sample\",\"file_name\":\"sample\",\"size_bytes\":-9007199254740993}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/prepare-upload",
            },
            mock.Requests
        );
    }
}
