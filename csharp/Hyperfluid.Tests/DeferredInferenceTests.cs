// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DeferredInferenceTests
{
    [Fact]
    public async Task RetrieveOrganizationSapienceAsyncUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"active_jobs\":-9007199254740993,\"queued_items\":9007199254740993,\"queued_items_limit\":-9007199254740993,\"retention_hours_default\":123456789,\"stored_bytes\":-9007199254740993,\"stored_bytes_limit\":9007199254740993}"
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
