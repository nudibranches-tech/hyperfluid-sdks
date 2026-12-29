// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class EgressReviewsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"harbor_id\":\"sample\",\"harbor_slug\":\"sample\",\"item\":{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"},\"list_name\":\"sample\"}]"
        );
        await mock.Client.Egress.Reviews.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Accept()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"refused\"}"
        );
        await mock.Client.Egress.Reviews.AcceptAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            "item_key",
            PerseidMock.Decode<global::Hyperfluid.Models.AcceptEgressItemRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/accept",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Escalate()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"refused\"}"
        );
        await mock.Client.Egress.Reviews.EscalateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            "item_key",
            PerseidMock.Decode<global::Hyperfluid.Models.EscalateEgressItemRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/escalate",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Refuse()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"refused\"}"
        );
        await mock.Client.Egress.Reviews.RefuseAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            "item_key",
            PerseidMock.Decode<global::Hyperfluid.Models.RefuseEgressItemRequest>("{\"comment\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/refuse",
            },
            mock.Requests
        );
    }
}
