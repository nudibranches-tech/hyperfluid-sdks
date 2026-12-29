// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class StreamConnectorsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":-2147483648,\"state\":\"sample\"}],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.StreamConnectors.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors",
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
            "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":2147483647,\"state\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.StreamConnectors.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateStreamConnectorRequest>(
                "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"config_schema\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"default_tasks_max\":123456789,\"direction\":\"sink\",\"display_name\":\"sample\",\"external_endpoint\":false,\"kind\":\"sample\",\"license\":\"sample\",\"max_tasks_max\":123456789,\"plugin_version\":\"sample\"}]"
        );
        await mock.Client.StreamConnectors.ListCatalogAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors/catalog" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":2147483647,\"state\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.StreamConnectors.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.StreamConnectors.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":2147483647,\"state\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.StreamConnectors.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateStreamConnectorRequest>("{}")
        );
        Assert.Equal(new[] { "PATCH /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task CreateAction()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":2147483647,\"state\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.StreamConnectors.CreateActionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.StreamConnectorActionRequest>("{\"action\":\"pause\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6/actions" },
            mock.Requests
        );
    }
}
