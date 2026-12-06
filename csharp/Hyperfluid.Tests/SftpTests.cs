// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SftpTests
{
    [Fact]
    public async Task ListHarborSftpAccounts()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"access\":\"read_only\",\"authorized_keys\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_type\":\"sample\",\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"login\":\"sample\",\"prefix\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"source_restriction_unenforceable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.Sftp.ListHarborSftpAccountsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts" }, mock.Requests);
    }

    [Fact]
    public async Task CreateHarborSftpAccount()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access\":\"read_only\",\"authorized_keys\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_type\":\"sample\",\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"login\":\"sample\",\"prefix\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"source_restriction_unenforceable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Sftp.CreateHarborSftpAccountAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSftpAccountRequest>(
                "{\"access\":\"read_only\",\"authorized_keys\":[{\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"login\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveHarborSftpAccount()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access\":\"read_only\",\"authorized_keys\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_type\":\"sample\",\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"login\":\"sample\",\"prefix\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"source_restriction_unenforceable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Sftp.RetrieveHarborSftpAccountAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteHarborSftpAccount()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Sftp.DeleteHarborSftpAccountAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateHarborSftpAccount()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access\":\"read_only\",\"authorized_keys\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_type\":\"sample\",\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"login\":\"sample\",\"prefix\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"source_restriction_unenforceable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Sftp.UpdateHarborSftpAccountAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchSftpAccountRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateHarborSftpAccountKey()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"fingerprint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key_type\":\"sample\",\"public_key\":\"sample\"}"
        );
        await mock.Client.Sftp.CreateHarborSftpAccountKeyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SftpKeyInput>("{\"public_key\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteHarborSftpAccountKey()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Sftp.DeleteHarborSftpAccountKeyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHarborSftpBuckets()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"bucket\":\"sample\",\"source_restrictions_enforceable\":false,\"zone_id\":\"sample\"}]"
        );
        await mock.Client.Sftp.ListHarborSftpBucketsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-buckets" }, mock.Requests);
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"public_exposure_available\":false,\"zones\":[{\"conditions\":[{\"status\":\"sample\",\"type\":\"sample\"}],\"downloads_need_small_reads\":false,\"enabled\":true,\"host_key_fingerprints\":[\"sample\"],\"host_keys_scannable\":true,\"source_restrictions_enforceable\":false,\"zone_id\":\"sample\"}]}"
        );
        await mock.Client.Sftp.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"public_exposure_available\":false,\"zones\":[{\"conditions\":[{\"status\":\"sample\",\"type\":\"sample\"}],\"downloads_need_small_reads\":false,\"enabled\":true,\"host_key_fingerprints\":[\"sample\"],\"host_keys_scannable\":true,\"source_restrictions_enforceable\":false,\"zone_id\":\"sample\"}]}"
        );
        await mock.Client.Sftp.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchSftpSettingsRequest>("{\"exposure\":\"tcp_route\"}")
        );
        Assert.Equal(
            new[] { "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp" },
            mock.Requests
        );
    }
}
