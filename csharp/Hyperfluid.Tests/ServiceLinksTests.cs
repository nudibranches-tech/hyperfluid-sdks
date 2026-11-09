// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ServiceLinksTests
{
    [Fact]
    public async Task RetrieveOrganizationHarborEnvironmentMap()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"links\":[{\"consumer\":{\"kind\":\"ContainerApp\",\"name\":\"sample\"},\"harbor\":{\"name\":\"sample\"},\"name\":\"sample\",\"ports\":[{\"port\":123456789,\"protocol\":\"sample\"}],\"ready\":false,\"target\":{\"kind\":\"Airflow\",\"name\":\"sample\"}}],\"services\":[{\"exposed\":false,\"kind\":\"ContainerApp\",\"name\":\"sample\"}]}"
        );
        await mock.Client.ServiceLinks.RetrieveOrganizationHarborEnvironmentMapAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/environment-map",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"consumer\":{\"kind\":\"ContainerApp\",\"name\":\"sample\"},\"harbor\":{\"name\":\"sample\"},\"name\":\"sample\",\"ports\":[{\"port\":-2147483648,\"protocol\":\"sample\"}],\"ready\":false,\"target\":{\"kind\":\"Trino\",\"name\":\"sample\"}}]"
        );
        await mock.Client.ServiceLinks.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links",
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
            "{\"consumer\":{\"kind\":\"ContainerApp\",\"name\":\"sample\"},\"harbor\":{\"name\":\"sample\"},\"name\":\"sample\",\"ports\":[{\"port\":-2147483648,\"protocol\":\"sample\"}],\"ready\":false,\"target\":{\"kind\":\"Trino\",\"name\":\"sample\"}}"
        );
        await mock.Client.ServiceLinks.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateServiceLinkRequestBody>(
                "{\"consumer\":{\"kind\":\"ContainerApp\",\"name\":\"sample\"},\"target\":{\"kind\":\"Trino\",\"name\":\"sample\"}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ServiceLinks.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links/name",
            },
            mock.Requests
        );
    }
}
