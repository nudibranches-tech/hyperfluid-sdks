// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DeferredInferenceTests
{
    [Fact]
    public async Task ListOrganizationSapienceAsyncCounts()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"batches\":-9007199254740993,\"files\":9007199254740993,\"requests\":-9007199254740993}"
        );
        await mock.Client.DeferredInference.ListOrganizationSapienceAsyncCountsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-counts" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationSapienceAsyncRetention()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"default_hours\":123456789,\"hours\":-2147483648,\"max_hours\":123456789,\"min_hours\":-2147483648,\"source\":\"organization\"}"
        );
        await mock.Client.DeferredInference.RetrieveOrganizationSapienceAsyncRetentionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationSapienceAsyncRetention()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"default_hours\":123456789,\"hours\":-2147483648,\"max_hours\":123456789,\"min_hours\":-2147483648,\"source\":\"organization\"}"
        );
        await mock.Client.DeferredInference.UpdateOrganizationSapienceAsyncRetentionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetLlmAsyncRetentionBody>("{\"hours\":-2147483648}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationSapienceAsyncUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"active_jobs\":-9007199254740993,\"limits\":{\"max_batch_lines\":-123456789,\"max_completion_window_hours\":-123456789,\"max_file_bytes\":-9007199254740993,\"max_queued_items_per_org\":123456789,\"max_stored_bytes_per_org\":9007199254740993,\"metadata_retention_days\":123456789,\"per_org_in_flight\":123456789},\"queued_items\":-9007199254740993,\"queued_items_limit\":9007199254740993,\"retention_hours_default\":-2147483648,\"stored_bytes\":9007199254740993,\"stored_bytes_limit\":-9007199254740993}"
        );
        await mock.Client.DeferredInference.RetrieveOrganizationSapienceAsyncUsageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-usage" },
            mock.Requests
        );
    }
}
