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
            "{\"broker_replicas\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"min_insync_replicas\":-2147483648,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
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
            "{\"broker_replicas\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"min_insync_replicas\":-2147483648,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.KafkaServices.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateKafkaHfServiceRequest>("{}")
        );
        Assert.Equal(new[] { "PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveLastBundle()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await using var body = await mock.Client.KafkaServices.RetrieveLastBundleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal("sample", System.Text.Encoding.UTF8.GetString(await body.ReadAsBytesAsync()));
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/last-bundle" },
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
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"broker_replicas\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"min_insync_replicas\":-2147483648,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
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
            "{\"broker_replicas\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"min_insync_replicas\":-2147483648,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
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
