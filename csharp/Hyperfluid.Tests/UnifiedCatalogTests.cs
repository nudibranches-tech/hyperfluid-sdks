// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class UnifiedCatalogTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"by_catalog\":{\"alpha\":[\"sample\"]},\"by_data_dock\":{\"alpha\":[\"sample\"]},\"by_schema\":{\"alpha\":[\"sample\"]},\"data_dock_counts\":{\"alpha\":123456789},\"last_updated\":\"2023-12-31T23:59:59.999-05:30\",\"search_index\":{\"alpha\":[\"sample\"]},\"tables\":{\"alpha\":{\"catalog_name\":\"sample\",\"column_count\":2147483647,\"columns\":[{\"data_type\":\"sample\",\"name\":\"sample\"}],\"data_dock_host\":\"sample\",\"data_dock_id\":\"sample\",\"data_dock_name\":\"sample\",\"data_dock_port\":-123456789,\"data_dock_type\":\"sample\",\"id\":\"sample\",\"schema_name\":\"sample\",\"status\":\"sample\",\"table_name\":\"sample\"}},\"total_count\":123456789}"
        );
        await mock.Client.UnifiedCatalog.RetrieveAsync();
        Assert.Equal(new[] { "GET /api/v1/unified-catalog" }, mock.Requests);
    }
}
