// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DeferredInferenceAsyncFilesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"bytes\":9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"filename\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"public_id\":\"sample\",\"purpose\":\"batch_output\",\"site\":\"sample\",\"state\":\"uploading\"}],\"has_more\":true}"
        );
        await mock.Client.DeferredInference.AsyncFiles.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"bytes\":-9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"filename\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"public_id\":\"sample\",\"purpose\":\"batch_output\",\"site\":\"sample\",\"state\":\"uploading\"}"
        );
        await mock.Client.DeferredInference.AsyncFiles.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
