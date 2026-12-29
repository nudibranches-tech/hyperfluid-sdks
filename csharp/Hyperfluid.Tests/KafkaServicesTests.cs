// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaServicesTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"authorization\":\"grants\",\"broker_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"min_insync_replicas\":-123456789,\"name\":\"sample\",\"replication_factor\":-2147483648,\"schema_registry_enabled\":false,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaServices.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteKafkaHfService()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.KafkaServices.DeleteKafkaHfServiceAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"authorization\":\"grants\",\"broker_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"min_insync_replicas\":-123456789,\"name\":\"sample\",\"replication_factor\":-2147483648,\"schema_registry_enabled\":false,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaServices.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateKafkaHfServiceRequest>("{}")
        );
        Assert.Equal(new[] { "PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveClusterCa()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"pem\":\"sample\"}");
        await mock.Client.KafkaServices.RetrieveClusterCaAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/cluster-ca" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveMetadata()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.KafkaServices.RetrieveMetadataAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metadata" },
            mock.Requests
        );
    }

    [Fact]
    public async Task NodePoolMigration()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"phase\":\"sample\"}");
        await mock.Client.KafkaServices.NodePoolMigrationAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/node-pool-migration" },
            mock.Requests
        );
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"authorization\":\"grants\",\"broker_replicas\":2147483647,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"min_insync_replicas\":-123456789,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.KafkaServices.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services",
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
            "{\"authorization\":\"grants\",\"broker_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"min_insync_replicas\":-123456789,\"name\":\"sample\",\"replication_factor\":-2147483648,\"schema_registry_enabled\":false,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaServices.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateKafkaHfServiceRequest>("{\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteKafkaHfServiceByHarbor()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.KafkaServices.DeleteKafkaHfServiceByHarborAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
