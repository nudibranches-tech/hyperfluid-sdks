// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class BucketsObjectsVersionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"common_prefixes\":[\"sample\"],\"is_truncated\":true,\"prefix\":\"sample\",\"versions\":[{\"is_delete_marker\":true,\"is_latest\":true,\"key\":\"sample\",\"last_modified\":\"sample\",\"version_id\":\"sample\"}]}"
        );
        await mock.Client.Buckets.Objects.Versions.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects/versions" },
            mock.Requests
        );
    }
}
