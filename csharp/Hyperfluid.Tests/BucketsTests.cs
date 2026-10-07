// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class BucketsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"harbor_name\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"zone_id\":\"sample\"}]"
        );
        await mock.Client.Buckets.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets" }, mock.Requests);
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"harbor_name\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"zone_id\":\"sample\"}"
        );
        await mock.Client.Buckets.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateHfBucketRequest>("{\"name\":\"sample\"}")
        );
        Assert.Equal(new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets" }, mock.Requests);
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"sample\",\"freeze_writes\":true,\"harbor_name\":\"sample\",\"name\":\"sample\",\"quota_is_default\":false,\"ready\":true,\"region\":\"sample\",\"s3_gateway_enabled\":true,\"zone_id\":\"sample\"}"
        );
        await mock.Client.Buckets.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "bucket_name");
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Buckets.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "bucket_name");
        Assert.Equal(
            new[] { "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"harbor_name\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"zone_id\":\"sample\"}"
        );
        await mock.Client.Buckets.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.PatchHfBucketRequest>("{}")
        );
        Assert.Equal(
            new[] { "PATCH /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ArchiveExport()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_bucket_name\":\"sample\",\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"processing\",\"strip_prefix\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Buckets.ArchiveExportAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.ArchiveExportRequest>(
                "{\"destination_bucket_name\":\"sample\",\"destination_file_name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-export" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ArchiveImport()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_bucket_name\":\"sample\",\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"processing\",\"strip_prefix\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Buckets.ArchiveImportAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.ArchiveImportRequest>(
                "{\"destination_bucket_name\":\"sample\",\"file_path\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ArchiveImportAbortMultipart()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Buckets.ArchiveImportAbortMultipartAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.AbortMultipartUploadRequest>(
                "{\"bucket\":\"sample\",\"key\":\"sample\",\"upload_id\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/abort-multipart",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ArchiveImportCompleteMultipart()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Buckets.ArchiveImportCompleteMultipartAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.CompleteMultipartUploadRequest>(
                "{\"bucket\":\"sample\",\"key\":\"sample\",\"parts\":[{\"e_tag\":\"sample\",\"part_number\":-2147483648}],\"upload_id\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/complete-multipart",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ArchiveImportPrepare()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"upload_type\":\"simple\",\"file_path\":\"sample\",\"upload_url\":\"sample\"}"
        );
        await mock.Client.Buckets.ArchiveImportPrepareAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.PrepareArchiveImportRequest>(
                "{\"destination_bucket_name\":\"sample\",\"destination_file_name\":\"sample\",\"file_size\":9007199254740993}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/prepare",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ArchiveOperations()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"bucket_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_bucket_name\":\"sample\",\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"processing\",\"strip_prefix\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.Buckets.ArchiveOperationsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveArchiveOperation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_bucket_name\":\"sample\",\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"processing\",\"strip_prefix\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Buckets.RetrieveArchiveOperationAsync(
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
    public async Task DownloadArchiveOperation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"expires_in_seconds\":-9007199254740993,\"url\":\"sample\"}"
        );
        await mock.Client.Buckets.DownloadArchiveOperationAsync(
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

    [Fact]
    public async Task ListCredentials()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access_key\":\"sample\",\"endpoint\":\"sample\",\"secret_key\":\"sample\"}"
        );
        await mock.Client.Buckets.ListCredentialsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/credentials" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListObjects()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"common_prefixes\":[\"sample\"],\"is_truncated\":false,\"objects\":[{\"key\":\"sample\",\"last_modified\":\"sample\",\"size\":9007199254740993}],\"prefix\":\"sample\"}"
        );
        await mock.Client.Buckets.ListObjectsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "bucket_name");
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects" },
            mock.Requests
        );
    }
}
