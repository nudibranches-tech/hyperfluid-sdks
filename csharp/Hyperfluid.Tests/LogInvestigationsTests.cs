// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class LogInvestigationsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"waiting_for_session\",\"steps_total\":123456789,\"subject\":{\"id\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\"}}]"
        );
        await mock.Client.LogInvestigations.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"elapsed_ms\":9007199254740993,\"events\":[{\"kind\":\"run_status\",\"elapsed_ms\":9007199254740993,\"status\":\"paused\",\"step\":-2147483648,\"steps_max\":-123456789,\"tokens_max\":9007199254740993,\"tokens_used\":9007199254740993,\"turn\":123456789}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"lines\":[{\"message\":\"sample\",\"ts\":\"2024-03-15T10:30:45.123+02:00\"}],\"masked\":{\"by_kind\":{\"alpha\":2147483647},\"total\":2147483647},\"model\":\"sample\",\"status\":\"finished\",\"step\":-123456789,\"steps_max\":-2147483648,\"subject\":{\"id\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\"},\"tokens_max\":9007199254740993,\"tokens_used\":9007199254740993,\"turn\":123456789,\"view\":{\"end\":\"2023-12-31T23:59:59.999-05:30\",\"start\":\"2023-12-31T23:59:59.999-05:30\"}}"
        );
        await mock.Client.LogInvestigations.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateLogInvestigationRequest>(
                "{\"lines\":[{\"message\":\"sample\",\"ts\":\"2023-12-31T23:59:59.999-05:30\"}],\"subject\":{\"kind\":\"container_app\",\"id\":\"00000000-0000-0000-0000-000000000000\"},\"view\":{\"end\":\"2024-03-15T10:30:45.123+02:00\",\"start\":\"2023-12-31T23:59:59.999-05:30\"}}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteAll()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"deleted\":-9007199254740993}");
        await mock.Client.LogInvestigations.DeleteAllAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"elapsed_ms\":9007199254740993,\"events\":[{\"kind\":\"run_status\",\"elapsed_ms\":9007199254740993,\"status\":\"paused\",\"step\":-2147483648,\"steps_max\":-123456789,\"tokens_max\":9007199254740993,\"tokens_used\":9007199254740993,\"turn\":123456789}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"lines\":[{\"message\":\"sample\",\"ts\":\"2024-03-15T10:30:45.123+02:00\"}],\"masked\":{\"by_kind\":{\"alpha\":2147483647},\"total\":2147483647},\"model\":\"sample\",\"status\":\"finished\",\"step\":-123456789,\"steps_max\":-2147483648,\"subject\":{\"id\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\"},\"tokens_max\":9007199254740993,\"tokens_used\":9007199254740993,\"turn\":123456789,\"view\":{\"end\":\"2023-12-31T23:59:59.999-05:30\",\"start\":\"2023-12-31T23:59:59.999-05:30\"}}"
        );
        await mock.Client.LogInvestigations.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.LogInvestigations.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Credential()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.LogInvestigations.CredentialAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/credential",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListEvents()
    {
        using var mock = new PerseidMock(
            200,
            "text/event-stream",
            "data: {\"kind\":\"run_status\",\"elapsed_ms\":-9007199254740993,\"status\":\"finished\",\"step\":2147483647,\"steps_max\":-123456789,\"tokens_max\":9007199254740993,\"tokens_used\":-9007199254740993,\"turn\":2147483647}\n\n"
        );
        await using var stream = await mock.Client.LogInvestigations.ListEventsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Feedback()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.LogInvestigations.FeedbackAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.LogInvestigationFeedbackRequest>("{\"useful\":false}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/feedback",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateFollowUp()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.LogInvestigations.CreateFollowUpAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.FollowUpLogInvestigationRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/follow-ups",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Steer()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.LogInvestigations.SteerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SteerLogInvestigationRequest>("{\"message\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/steer",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Stop()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.LogInvestigations.StopAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop",
            },
            mock.Requests
        );
    }
}
