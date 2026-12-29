// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class BackupTargetsTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_path\":\"sample\",\"endpoint_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"insecure\":true,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"retention_days\":-123456789,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.BackupTargets.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"access_key_secret_name\":\"sample\",\"destination_path\":\"sample\",\"endpoint_url\":\"sample\",\"retention_days\":123456789,\"secret_access_key_secret_name\":\"sample\"}"
        );
        await mock.Client.BackupTargets.RetrieveCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.BackupTargets.DeleteCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.BackupTargets.UpdateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchBackupTargetCrdRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListVolumePoints()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"restorable_points\":-2147483648}");
        await mock.Client.BackupTargets.ListVolumePointsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-points",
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
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_path\":\"sample\",\"endpoint_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"insecure\":true,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"retention_days\":-123456789,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.BackupTargets.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets",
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
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_path\":\"sample\",\"endpoint_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"insecure\":true,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"retention_days\":-123456789,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.BackupTargets.CreateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateBackupTargetCrdRequestBody>(
                "{\"name\":\"sample\",\"source\":{\"mode\":\"internal\",\"bucket_name\":\"sample\"}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/crd",
            },
            mock.Requests
        );
    }
}
