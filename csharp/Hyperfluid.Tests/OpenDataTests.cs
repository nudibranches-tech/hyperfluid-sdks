// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OpenDataTests
{
    [Fact]
    public async Task RetrieveCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"datasets\":[{\"columns\":[{\"description\":\"sample\",\"name\":\"sample\",\"trino_type\":\"sample\"}],\"csv_delimiter\":\"sample\",\"description\":\"sample\",\"estimated_size_mb\":2147483647,\"id\":\"sample\",\"license\":\"sample\",\"name\":\"sample\",\"provider\":\"sample\",\"update_frequency\":\"sample\",\"url\":\"sample\"}]}"
        );
        await mock.Client.OpenData.RetrieveCatalogAsync();
        Assert.Equal(new[] { "GET /api/v1/open-data/catalog" }, mock.Requests);
    }

    [Fact]
    public async Task ListConnectors()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"connectors\":[{\"category\":\"sample\",\"description\":\"sample\",\"params_schema\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"region\":\"sample\",\"slug\":\"sample\",\"title\":\"sample\"}]}"
        );
        await mock.Client.OpenData.ListConnectorsAsync();
        Assert.Equal(new[] { "GET /api/v1/opendata/connectors" }, mock.Requests);
    }

    [Fact]
    public async Task CreateIngestion()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":true,\"suspended\":false,\"type\":\"sample\"}"
        );
        await mock.Client.OpenData.CreateIngestionAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateConnectorIngestRequest>(
                "{\"connector_slug\":\"sample\",\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"params\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"pipeline\":{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"organization_slug\":\"sample\"},\"schema_name\":\"sample\",\"table_name\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/opendata/ingestions" }, mock.Requests);
    }
}
