// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaClientsSecretTests
{
    [Fact]
    public async Task Reveal()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"audience\":\"sample\",\"client_secret\":\"sample\",\"keycloak_client_id\":\"sample\",\"token_endpoint\":\"sample\"}"
        );
        await mock.Client.KafkaClients.Secret.RevealAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/reveal" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Rotate()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.KafkaClients.Secret.RotateAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/rotate" },
            mock.Requests
        );
    }
}
