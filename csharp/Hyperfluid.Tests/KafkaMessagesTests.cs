// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaMessagesTests
{
    [Fact]
    public async Task CreateKafkaServiceLiveTopicMessage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"offset\":-9007199254740993,\"partition\":123456789,\"timestamp_ms\":-9007199254740993}"
        );
        await mock.Client.KafkaMessages.CreateKafkaServiceLiveTopicMessageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "topic_name",
            PerseidMock.Decode<global::Hyperfluid.Models.ProduceKafkaMessageRequest>(
                "{\"value\":\"sample\",\"value_encoding\":\"json\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/messages",
            },
            mock.Requests
        );
    }
}
