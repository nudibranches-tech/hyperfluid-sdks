// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaClientsTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"pending\",\"role\":\"connect\",\"secret_revealable\":false,\"secret_version\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaClients.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.KafkaClients.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"pending\",\"role\":\"connect\",\"secret_revealable\":false,\"secret_version\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaClients.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateKafkaHfClientRequest>("{}")
        );
        Assert.Equal(new[] { "PATCH /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveConnectionInfo()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"audience\":\"sample\",\"cluster_ca_available\":false,\"granted_topics\":[\"sample\"],\"sasl_mechanism\":\"sample\",\"security_protocol\":\"sample\"}"
        );
        await mock.Client.KafkaClients.RetrieveConnectionInfoAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/connection-info" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListKafkaServiceClients()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"ready\",\"role\":\"console\",\"secret_revealable\":false,\"secret_version\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.KafkaClients.ListKafkaServiceClientsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/clients" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateKafkaServiceClient()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"pending\",\"role\":\"connect\",\"secret_revealable\":false,\"secret_version\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaClients.CreateKafkaServiceClientAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateKafkaHfClientRequest>("{\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/clients" },
            mock.Requests
        );
    }
}
