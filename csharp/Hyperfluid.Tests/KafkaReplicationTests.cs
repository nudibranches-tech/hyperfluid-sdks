// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaReplicationTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"connectors\":[{\"name\":\"sample\",\"state\":\"sample\",\"tasks\":[{\"id\":-2147483648,\"state\":\"sample\"}]}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"phase\":\"pending\",\"source_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"topics_pattern\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaReplication.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.KafkaReplication.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"connectors\":[{\"name\":\"sample\",\"state\":\"sample\",\"tasks\":[{\"id\":-2147483648,\"state\":\"sample\"}]}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"phase\":\"pending\",\"source_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"topics_pattern\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaReplication.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateKafkaHfReplicationRequest>("{}")
        );
        Assert.Equal(new[] { "PATCH /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"connectors\":[{\"name\":\"sample\",\"state\":\"sample\",\"tasks\":[{\"id\":123456789,\"state\":\"sample\"}]}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"phase\":\"running\",\"source_kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"target_kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"topics_pattern\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.KafkaReplication.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications",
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
            "{\"connectors\":[{\"name\":\"sample\",\"state\":\"sample\",\"tasks\":[{\"id\":-2147483648,\"state\":\"sample\"}]}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"phase\":\"pending\",\"source_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"topics_pattern\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaReplication.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateKafkaHfReplicationRequest>(
                "{\"name\":\"sample\",\"source_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"topics_pattern\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications",
            },
            mock.Requests
        );
    }
}
