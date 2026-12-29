// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaServicesRebalanceTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"state\":\"sample\"}");
        await mock.Client.KafkaServices.Rebalance.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"state\":\"sample\"}");
        await mock.Client.KafkaServices.Rebalance.CreateAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Approve()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"state\":\"sample\"}");
        await mock.Client.KafkaServices.Rebalance.ApproveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ApproveKafkaRebalanceRequest>("{\"request_id\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance/approve" },
            mock.Requests
        );
    }
}
