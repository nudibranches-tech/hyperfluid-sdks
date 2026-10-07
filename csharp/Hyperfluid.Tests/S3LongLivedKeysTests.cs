// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class S3LongLivedKeysTests
{
    [Fact]
    public async Task ListHarborS3Keys()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"access_key_id\":\"sample\",\"active\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_generated\":false,\"is_platform_managed\":true,\"key_epoch\":-123456789,\"permissions\":[\"sample\"],\"scopes\":[\"sample\"],\"subject\":\"sample\",\"tenant\":\"sample\"}]"
        );
        await mock.Client.S3LongLivedKeys.ListHarborS3KeysAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys" }, mock.Requests);
    }

    [Fact]
    public async Task CreateHarborS3Key()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access_key_id\":\"sample\",\"endpoint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key_epoch\":123456789,\"region\":\"sample\",\"secret_access_key\":\"sample\",\"tenant\":\"sample\"}"
        );
        await mock.Client.S3LongLivedKeys.CreateHarborS3KeyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.IssueS3KeyRequest>(
                "{\"service_account_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys" }, mock.Requests);
    }

    [Fact]
    public async Task RevokeS3Key()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also_revoked\":[\"sample\"],\"effective_within_seconds\":123456789,\"id\":\"00000000-0000-0000-0000-000000000000\",\"revoked_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.S3LongLivedKeys.RevokeS3KeyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateHarborScopedS3Key()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access_key_id\":\"sample\",\"endpoint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key_epoch\":123456789,\"permissions\":[\"sample\"],\"region\":\"sample\",\"scopes\":[\"sample\"],\"secret_access_key\":\"sample\",\"service_account_client_id\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"tenant\":\"sample\"}"
        );
        await mock.Client.S3LongLivedKeys.CreateHarborScopedS3KeyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.IssueScopedS3KeyRequest>(
                "{\"permissions\":[\"sample\"],\"scopes\":[{\"bucket\":\"sample\"}]}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/scoped-s3-keys" },
            mock.Requests
        );
    }
}
