// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaTopicsLiveTopicsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"drift\":\"unmanaged\",\"internal\":false,\"name\":\"sample\",\"partitions\":-2147483648,\"replication_factor\":123456789}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"reachability\":\"unreachable\",\"total\":-9007199254740993}"
        );
        await mock.Client.KafkaTopics.LiveTopics.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Adopt()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"config\":{\"alpha\":\"sample\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"partitions\":-2147483648,\"status\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaTopics.LiveTopics.AdoptAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "topic_name"
        );
        Assert.Equal(
            new[] { "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/adopt" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListConfigs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"configs\":[{\"name\":\"sample\",\"read_only\":false,\"sensitive\":true,\"source\":\"sample\"}]}"
        );
        await mock.Client.KafkaTopics.LiveTopics.ListConfigsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "topic_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/configs" },
            mock.Requests
        );
    }
}
