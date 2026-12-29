// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaAccessesTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"full_access\":false,\"grants\":[{\"name\":\"sample\",\"operations\":[\"delete\"],\"pattern_type\":\"literal\",\"resource_type\":\"topic\"}],\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaAccesses.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.KafkaAccesses.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"full_access\":false,\"grants\":[{\"name\":\"sample\",\"operations\":[\"delete\"],\"pattern_type\":\"literal\",\"resource_type\":\"topic\"}],\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaAccesses.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateKafkaHfAccessRequest>("{}")
        );
        Assert.Equal(new[] { "PATCH /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task ListKafkaServiceAccesses()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"full_access\":true,\"grants\":[{\"name\":\"sample\",\"operations\":[\"write\"],\"pattern_type\":\"prefixed\",\"resource_type\":\"topic\"}],\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"deleting\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.KafkaAccesses.ListKafkaServiceAccessesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateKafkaServiceAccess()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"full_access\":false,\"grants\":[{\"name\":\"sample\",\"operations\":[\"delete\"],\"pattern_type\":\"literal\",\"resource_type\":\"topic\"}],\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaAccesses.CreateKafkaServiceAccessAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateKafkaHfAccessRequest>(
                "{\"client_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses" },
            mock.Requests
        );
    }
}
