// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaTopicsTests
{
    [Fact]
    public async Task RetrieveKafkaServiceBroker()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"brokers\":[{\"host\":\"sample\",\"id\":-2147483648,\"port\":2147483647}],\"partition_count\":9007199254740993,\"reachability\":\"unreachable\",\"topic_count\":9007199254740993}"
        );
        await mock.Client.KafkaTopics.RetrieveKafkaServiceBrokerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/broker" }, mock.Requests);
    }
}
