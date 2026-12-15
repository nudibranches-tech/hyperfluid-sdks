// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilRunsTests
{
    [Fact]
    public async Task Retry()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"attempt\":-2147483648,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"nothing_to_change\":false,\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"rebased_over\":-123456789,\"status\":\"taken_over\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":9007199254740993,\"tokens_out\":-9007199254740993}"
        );
        await mock.Client.Yggdrasil.Runs.RetryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RetryRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Stop()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"attempt\":-2147483648,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"nothing_to_change\":false,\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"rebased_over\":-123456789,\"status\":\"taken_over\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":9007199254740993,\"tokens_out\":-9007199254740993}"
        );
        await mock.Client.Yggdrasil.Runs.StopAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveTimeline()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"run_id\":\"00000000-0000-0000-0000-000000000000\",\"stages\":[{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"status\":\"queued\"}],\"status\":\"starting\",\"usage\":{\"tokens_in\":9007199254740993,\"tokens_out\":9007199254740993}}"
        );
        await mock.Client.Yggdrasil.Runs.RetrieveTimelineAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/timeline",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveTranscript()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bytes\":-2147483648,\"complete\":true,\"messages\":[{\"completed\":false,\"content\":\"sample\",\"created_at\":\"sample\",\"id\":\"sample\",\"parts\":[{\"kind\":\"text\",\"text\":\"sample\"}],\"role\":\"assistant\",\"session_id\":\"sample\"}],\"parts\":[{\"kind\":\"message\",\"role\":\"prompt\",\"text\":\"sample\"}],\"run_id\":\"00000000-0000-0000-0000-000000000000\",\"shape\":\"parts\"}"
        );
        await mock.Client.Yggdrasil.Runs.RetrieveTranscriptAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/transcript",
            },
            mock.Requests
        );
    }
}
