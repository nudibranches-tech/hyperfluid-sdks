// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaSchemasTests
{
    [Fact]
    public async Task ListKafkaServiceLiveTopicSchemas()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.KafkaSchemas.ListKafkaServiceLiveTopicSchemasAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "topic_name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/schemas" },
            mock.Requests
        );
    }
}
