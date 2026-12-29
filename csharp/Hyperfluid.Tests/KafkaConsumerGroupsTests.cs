// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaConsumerGroupsTests
{
    [Fact]
    public async Task ListKafkaServiceConsumerGroups()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"group_id\":\"sample\",\"members\":-2147483648,\"state\":\"sample\",\"topics\":[\"sample\"]}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"reachability\":\"unreachable\",\"total\":-9007199254740993}"
        );
        await mock.Client.KafkaConsumerGroups.ListKafkaServiceConsumerGroupsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveKafkaServiceConsumerGroup()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"group_id\":\"sample\",\"members\":[{\"assignments\":[{\"partition\":2147483647,\"topic\":\"sample\"}],\"client_id\":\"sample\",\"host\":\"sample\",\"member_id\":\"sample\"}],\"offsets\":[{\"end_offset\":-9007199254740993,\"partition\":-123456789,\"topic\":\"sample\"}],\"protocol\":\"sample\",\"state\":\"sample\"}"
        );
        await mock.Client.KafkaConsumerGroups.RetrieveKafkaServiceConsumerGroupAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "group_id"
        );
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteKafkaServiceConsumerGroup()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.KafkaConsumerGroups.DeleteKafkaServiceConsumerGroupAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "group_id"
        );
        Assert.Equal(
            new[] { "DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id" },
            mock.Requests
        );
    }

    [Fact]
    public async Task OffsetsResetKafkaServiceConsumerGroup()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"dry_run\":false,\"offsets\":[{\"new_offset\":-9007199254740993,\"partition\":-123456789,\"topic\":\"sample\"}]}"
        );
        await mock.Client.KafkaConsumerGroups.OffsetsResetKafkaServiceConsumerGroupAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "group_id",
            PerseidMock.Decode<global::Hyperfluid.Models.ResetKafkaConsumerGroupOffsetsRequest>(
                "{\"dry_run\":false,\"target\":{\"kind\":\"latest\"},\"topics\":[{\"topic\":\"sample\"}]}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id/offsets/reset",
            },
            mock.Requests
        );
    }
}
