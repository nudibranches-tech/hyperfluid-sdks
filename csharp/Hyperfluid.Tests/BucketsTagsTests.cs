// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class BucketsTagsTests
{
    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"managed\":true}");
        await mock.Client.Buckets.Tags.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.SetBucketTagsRequest>(
                "{\"tags\":[{\"key\":\"sample\",\"value\":\"sample\"}]}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Buckets.Tags.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "bucket_name");
        Assert.Equal(
            new[] { "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags" },
            mock.Requests
        );
    }
}
