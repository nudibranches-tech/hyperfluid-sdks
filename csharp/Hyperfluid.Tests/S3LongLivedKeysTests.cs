// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class S3LongLivedKeysTests
{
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
