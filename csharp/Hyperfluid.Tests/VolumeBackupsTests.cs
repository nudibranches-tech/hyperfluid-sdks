// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class VolumeBackupsTests
{
    [Fact]
    public async Task ListOrganizationHarborVolumeBackupCoverage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"claim_name\":\"sample\",\"consecutive_failures\":-2147483648,\"in_flight\":false,\"point_count\":-2147483648,\"source_kind\":\"ContainerApp\",\"source_name\":\"sample\",\"workspace\":false}]"
        );
        await mock.Client.VolumeBackups.ListOrganizationHarborVolumeBackupCoverageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backup-coverage",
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
            "[{\"claim_name\":\"sample\",\"in_flight\":false,\"name\":\"sample\",\"origin\":\"Final\",\"source_kind\":\"DevWorkstation\",\"source_name\":\"sample\",\"workspace\":false}]"
        );
        await mock.Client.VolumeBackups.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups",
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
            "{\"claim_name\":\"sample\",\"in_flight\":false,\"name\":\"sample\",\"origin\":\"Final\",\"source_kind\":\"DevWorkstation\",\"source_name\":\"sample\",\"workspace\":false}"
        );
        await mock.Client.VolumeBackups.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateVolumeBackupRequest>("{\"claim_name\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups",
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
            "{\"claim_name\":\"sample\",\"in_flight\":false,\"name\":\"sample\",\"origin\":\"Final\",\"source_kind\":\"DevWorkstation\",\"source_name\":\"sample\",\"workspace\":false}"
        );
        await mock.Client.VolumeBackups.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups/name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationHarborVolumeRestores()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"backup_name\":\"sample\",\"claim_name\":\"sample\",\"consumer_kind\":\"ContainerApp\",\"consumer_name\":\"sample\",\"hold_retained\":true,\"in_flight\":false,\"mode\":\"InPlace\",\"name\":\"sample\",\"workspace\":true}]"
        );
        await mock.Client.VolumeBackups.ListOrganizationHarborVolumeRestoresAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationHarborVolumeRestore()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"backup_name\":\"sample\",\"claim_name\":\"sample\",\"consumer_kind\":\"ContainerApp\",\"consumer_name\":\"sample\",\"hold_retained\":true,\"in_flight\":false,\"mode\":\"InPlace\",\"name\":\"sample\",\"workspace\":true}"
        );
        await mock.Client.VolumeBackups.CreateOrganizationHarborVolumeRestoreAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateVolumeRestoreRequest>(
                "{\"backup_name\":\"sample\",\"consumer_kind\":\"DevWorkstation\",\"consumer_name\":\"sample\",\"mode\":\"NewClaim\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationHarborVolumeRestore()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"backup_name\":\"sample\",\"claim_name\":\"sample\",\"consumer_kind\":\"ContainerApp\",\"consumer_name\":\"sample\",\"hold_retained\":true,\"in_flight\":false,\"mode\":\"InPlace\",\"name\":\"sample\",\"workspace\":true}"
        );
        await mock.Client.VolumeBackups.RetrieveOrganizationHarborVolumeRestoreAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationHarborVolumeRestore()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.VolumeBackups.DeleteOrganizationHarborVolumeRestoreAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name",
            },
            mock.Requests
        );
    }
}
