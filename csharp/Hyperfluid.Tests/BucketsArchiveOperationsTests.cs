// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class BucketsArchiveOperationsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"bucket_name\":\"sample\",\"bytes_done\":9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"destination_bucket_name\":\"sample\",\"destination_is_transit\":true,\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"objects_done\":9007199254740993,\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"pending\",\"strip_prefix\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.Buckets.ArchiveOperations.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_name\":\"sample\",\"bytes_done\":9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"destination_bucket_name\":\"sample\",\"destination_is_transit\":true,\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"objects_done\":9007199254740993,\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"pending\",\"strip_prefix\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Buckets.ArchiveOperations.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Download()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"expires_in_seconds\":-9007199254740993,\"url\":\"sample\"}"
        );
        await mock.Client.Buckets.ArchiveOperations.DownloadAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/download",
            },
            mock.Requests
        );
    }
}
