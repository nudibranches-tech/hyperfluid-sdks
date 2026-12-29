// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DeferredInferenceAsyncJobsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"cancelled_items\":2147483647,\"completed_items\":-2147483648,\"completion_window_secs\":123456789,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_tags\":[\"sample\"],\"endpoint\":\"sample\",\"expired_items\":-2147483648,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"failed_items\":-2147483648,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"input_tokens\":9007199254740993,\"kind\":\"request\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"output_tokens\":9007199254740993,\"public_id\":\"sample\",\"required_certifications\":[\"sample\"],\"run_window\":\"any\",\"site\":\"sample\",\"state\":\"finalizing\",\"total_items\":123456789,\"validation_errors\":[{\"code\":\"sample\",\"message\":\"sample\"}]}],\"has_more\":true}"
        );
        await mock.Client.DeferredInference.AsyncJobs.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-jobs" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"cancelled_items\":123456789,\"completed_items\":-2147483648,\"completion_window_secs\":2147483647,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_tags\":[\"sample\"],\"endpoint\":\"sample\",\"expired_items\":2147483647,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"failed_items\":-2147483648,\"id\":\"00000000-0000-0000-0000-000000000000\",\"input_tokens\":9007199254740993,\"kind\":\"request\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"output_tokens\":-9007199254740993,\"public_id\":\"sample\",\"required_certifications\":[\"sample\"],\"run_window\":\"off_peak\",\"site\":\"sample\",\"state\":\"cancelling\",\"total_items\":-2147483648,\"validation_errors\":[{\"code\":\"sample\",\"message\":\"sample\"}]}"
        );
        await mock.Client.DeferredInference.AsyncJobs.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-jobs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Cancel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"cancelled_items\":123456789,\"completed_items\":-2147483648,\"completion_window_secs\":2147483647,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_tags\":[\"sample\"],\"endpoint\":\"sample\",\"expired_items\":2147483647,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"failed_items\":-2147483648,\"id\":\"00000000-0000-0000-0000-000000000000\",\"input_tokens\":9007199254740993,\"kind\":\"request\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"output_tokens\":-9007199254740993,\"public_id\":\"sample\",\"required_certifications\":[\"sample\"],\"run_window\":\"off_peak\",\"site\":\"sample\",\"state\":\"cancelling\",\"total_items\":-2147483648,\"validation_errors\":[{\"code\":\"sample\",\"message\":\"sample\"}]}"
        );
        await mock.Client.DeferredInference.AsyncJobs.CancelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-jobs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
            },
            mock.Requests
        );
    }
}
