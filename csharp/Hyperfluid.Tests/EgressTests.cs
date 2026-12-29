// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class EgressTests
{
    [Fact]
    public async Task GetOrganizationEgress()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"dropped_applied\":[\"sample\"],\"follows_platform\":true,\"items\":[{\"applied\":true,\"destination\":\"sample\",\"rule\":{},\"source\":\"platform\"}],\"list_missing\":true,\"offers\":[{\"applied\":false,\"platform_rule\":\"sample\",\"rules\":[{}]}],\"openings\":[{\"platform_rule\":\"sample\",\"required\":true,\"rules\":[{}],\"source\":\"storage_backend\"}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]},\"required\":[{\"platform_rule\":\"sample\",\"rules\":[{}]}]}"
        );
        await mock.Client.Egress.GetOrganizationEgressAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress" }, mock.Requests);
    }

    [Fact]
    public async Task SetOrganizationEgress()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"dropped_applied\":[\"sample\"],\"follows_platform\":true,\"items\":[{\"applied\":true,\"destination\":\"sample\",\"rule\":{},\"source\":\"platform\"}],\"list_missing\":true,\"offers\":[{\"applied\":false,\"platform_rule\":\"sample\",\"rules\":[{}]}],\"openings\":[{\"platform_rule\":\"sample\",\"required\":true,\"rules\":[{}],\"source\":\"storage_backend\"}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]},\"required\":[{\"platform_rule\":\"sample\",\"rules\":[{}]}]}"
        );
        await mock.Client.Egress.SetOrganizationEgressAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetOrganizationEgressRequest>("{\"follows_platform\":true}")
        );
        Assert.Equal(new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveExplain()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"destination\":\"sample\",\"verdict\":\"allowed\"}"
        );
        await mock.Client.Egress.RetrieveExplainAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/explain" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveMode()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"tenant_mode\":\"Audit\"}");
        await mock.Client.Egress.RetrieveModeAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/mode" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AcceptOffer()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"dropped_applied\":[\"sample\"],\"follows_platform\":true,\"items\":[{\"applied\":true,\"destination\":\"sample\",\"rule\":{},\"source\":\"platform\"}],\"list_missing\":true,\"offers\":[{\"applied\":false,\"platform_rule\":\"sample\",\"rules\":[{}]}],\"openings\":[{\"platform_rule\":\"sample\",\"required\":true,\"rules\":[{}],\"source\":\"storage_backend\"}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]},\"required\":[{\"platform_rule\":\"sample\",\"rules\":[{}]}]}"
        );
        await mock.Client.Egress.AcceptOfferAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "platform_rule",
            PerseidMock.Decode<global::Hyperfluid.Models.AcceptEgressOfferRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/offers/platform_rule/accept",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task GetHarborEgress()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"follows_organization\":false,\"items\":[{\"applied\":false,\"destination\":\"sample\",\"rule\":{},\"source\":\"organization_entry\"}],\"list_missing\":false,\"lists\":[{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"expired\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}],\"not_covered\":[{\"rule\":{}}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]}}"
        );
        await mock.Client.Egress.GetHarborEgressAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task SetHarborEgress()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"follows_organization\":false,\"items\":[{\"applied\":false,\"destination\":\"sample\",\"rule\":{},\"source\":\"organization_entry\"}],\"list_missing\":false,\"lists\":[{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"expired\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}],\"not_covered\":[{\"rule\":{}}],\"report\":{\"invalid\":[\"sample\"],\"missing_platform_rules\":[\"sample\"],\"not_covered\":[\"sample\"]}}"
        );
        await mock.Client.Egress.SetHarborEgressAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetHarborEgressRequest>("{\"follows_organization\":true}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDropped()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"count\":-9007199254740993,\"destination\":\"sample\",\"kind\":\"sample\",\"last_seen\":\"sample\"}]"
        );
        await mock.Client.Egress.ListDroppedAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/dropped",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListManagers()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"display_name\":\"sample\",\"kind\":\"sample\"}]"
        );
        await mock.Client.Egress.ListManagersAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/managers",
            },
            mock.Requests
        );
    }
}
