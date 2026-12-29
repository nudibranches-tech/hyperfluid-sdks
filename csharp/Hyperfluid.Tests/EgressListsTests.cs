// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class EgressListsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":true,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}]"
        );
        await mock.Client.Egress.Lists.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":true,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}"
        );
        await mock.Client.Egress.Lists.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateEgressListRequest>("{\"rules\":[{}]}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":true,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}"
        );
        await mock.Client.Egress.Lists.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":true,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}"
        );
        await mock.Client.Egress.Lists.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateEgressListRequest>("{\"rules\":[{}]}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Egress.Lists.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveImpact()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"attached\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"count\":123456789}"
        );
        await mock.Client.Egress.Lists.RetrieveImpactAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/impact",
            },
            mock.Requests
        );
    }
}
