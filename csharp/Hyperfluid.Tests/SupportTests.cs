// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SupportTests
{
    [Fact]
    public async Task ListTickets()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":\"high\",\"reference\":\"sample\",\"status\":\"pending_support\",\"subject\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.Support.ListTicketsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateTicket()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":\"high\",\"reference\":\"sample\",\"status\":\"pending_support\",\"subject\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Support.CreateTicketAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSupportTicketRequest>(
                "{\"body_markdown\":\"sample\",\"subject\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveTicket()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":\"high\",\"reference\":\"sample\",\"status\":\"pending_support\",\"subject\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Support.RetrieveTicketAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListTicketEvents()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"actor_display\":\"sample\",\"actor_kind\":\"org_user\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\"}]"
        );
        await mock.Client.Support.ListTicketEventsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListTicketMessages()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"author_display\":\"sample\",\"author_kind\":\"org_user\",\"body_markdown\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"ticket_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}]"
        );
        await mock.Client.Support.ListTicketMessagesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateTicketMessage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"author_display\":\"sample\",\"author_kind\":\"org_user\",\"body_markdown\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"ticket_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
        );
        await mock.Client.Support.CreateTicketMessageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSupportMessageRequest>("{\"body_markdown\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task StatusTicket()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":\"high\",\"reference\":\"sample\",\"status\":\"pending_support\",\"subject\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Support.StatusTicketAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateTicketStatusRequest>("{\"status\":\"open\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/status",
            },
            mock.Requests
        );
    }
}
