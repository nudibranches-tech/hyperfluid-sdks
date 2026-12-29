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
            "{\"config_applied\":{\"state\":\"pending\"},\"created_at\":\"sample\",\"freeze_writes\":false,\"harbor_name\":\"sample\",\"name\":\"sample\",\"quota_is_default\":true,\"ready\":false,\"region\":\"sample\",\"s3_gateway_enabled\":true,\"tags\":{\"managed\":true},\"zone_id\":\"sample\"}"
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
            "{\"bucket_name\":\"sample\",\"bytes_done\":9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"destination_bucket_name\":\"sample\",\"destination_is_transit\":true,\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"objects_done\":9007199254740993,\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"pending\",\"strip_prefix\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Buckets.ArchiveExportAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.ArchiveExportRequest>("{}")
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
            "{\"bucket_name\":\"sample\",\"bytes_done\":9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"destination_bucket_name\":\"sample\",\"destination_is_transit\":true,\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"objects_done\":9007199254740993,\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"pending\",\"strip_prefix\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Buckets.ArchiveImportAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.ArchiveImportRequest>("{\"file_path\":\"sample\"}")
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
                "{\"key\":\"sample\",\"upload_id\":\"sample\"}"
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
                "{\"key\":\"sample\",\"parts\":[{\"e_tag\":\"sample\",\"part_number\":-2147483648}],\"upload_id\":\"sample\"}"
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
    public async Task ArchiveImportPartUrls()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"part_urls\":[{\"part_number\":-123456789,\"upload_url\":\"sample\"}]}"
        );
        await mock.Client.Buckets.ArchiveImportPartUrlsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.SignArchivePartUrlsRequest>(
                "{\"part_numbers\":[-2147483648],\"upload_id\":\"sample\",\"upload_operation_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/part-urls",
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
                "{\"destination_file_name\":\"sample\",\"file_size\":9007199254740993}"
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
    public async Task DeleteArchiveImportUpload()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Buckets.DeleteArchiveImportUploadAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/uploads/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ArchiveTransit()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"max_source_bytes\":9007199254740993,\"max_upload_bytes\":-9007199254740993,\"retention_hours\":123456789}"
        );
        await mock.Client.Buckets.ArchiveTransitAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-transit" },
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
    public async Task RetrieveLifecycle()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"pending\":true,\"platform_abort_incomplete_multipart_days\":-2147483648,\"rules\":[{\"status\":\"disabled\"}],\"transition_classes\":[\"sample\"],\"transition_minimum_object_size\":\"sample\"}"
        );
        await mock.Client.Buckets.RetrieveLifecycleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateLifecycle()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"pending\":true,\"platform_abort_incomplete_multipart_days\":-2147483648,\"rules\":[{\"status\":\"disabled\"}],\"transition_classes\":[\"sample\"],\"transition_minimum_object_size\":\"sample\"}"
        );
        await mock.Client.Buckets.UpdateLifecycleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.SetBucketLifecycleRequest>(
                "{\"rules\":[{\"status\":\"enabled\"}]}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteLifecycle()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"pending\":true,\"platform_abort_incomplete_multipart_days\":-2147483648,\"rules\":[{\"status\":\"disabled\"}],\"transition_classes\":[\"sample\"],\"transition_minimum_object_size\":\"sample\"}"
        );
        await mock.Client.Buckets.DeleteLifecycleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveObjectLock()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"managed\":false,\"pending\":true,\"status\":\"not_enabled\"}"
        );
        await mock.Client.Buckets.RetrieveObjectLockAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/object-lock" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateObjectLock()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"managed\":false,\"pending\":true,\"status\":\"not_enabled\"}"
        );
        await mock.Client.Buckets.UpdateObjectLockAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.SetBucketObjectLockRequest>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/object-lock" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateObjectTransfer()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_name\":\"sample\",\"bytes_done\":9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"destination_bucket_name\":\"sample\",\"destination_is_transit\":true,\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"objects_done\":9007199254740993,\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"pending\",\"strip_prefix\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Buckets.CreateObjectTransferAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.TransferObjectsRequest>(
                "{\"destination_bucket_name\":\"sample\",\"operation\":\"copy\",\"selection\":{\"base_prefix\":\"sample\"}}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/object-transfers" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveVersioning()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"available\":false,\"status\":\"unversioned\"}");
        await mock.Client.Buckets.RetrieveVersioningAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/versioning" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateVersioning()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"available\":false,\"status\":\"unversioned\"}");
        await mock.Client.Buckets.UpdateVersioningAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            PerseidMock.Decode<global::Hyperfluid.Models.SetBucketVersioningRequest>("{\"status\":\"suspended\"}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/versioning" },
            mock.Requests
        );
    }
}
