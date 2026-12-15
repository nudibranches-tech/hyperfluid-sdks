// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class PetiteRequeteTests
{
    [Fact]
    public async Task ListHarborTinyQueryAnalyticsSlowQueries()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"status\":\"sample\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"}]"
        );
        await mock.Client.PetiteRequete.ListHarborTinyQueryAnalyticsSlowQueriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/slow-queries" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveHarborTinyQueryAnalyticsSummary()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"failed_queries\":-9007199254740993,\"success_rate\":-0.000123456789,\"successful_queries\":9007199254740993,\"total_queries\":9007199254740993}"
        );
        await mock.Client.PetiteRequete.RetrieveHarborTinyQueryAnalyticsSummaryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/summary" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHarborTinyQueryAnalyticsTrends()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"granularity\":\"sample\",\"points\":[{\"bucket\":\"2023-12-31T23:59:59.999-05:30\",\"failed_count\":-9007199254740993,\"query_count\":9007199254740993}]}"
        );
        await mock.Client.PetiteRequete.ListHarborTinyQueryAnalyticsTrendsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/trends" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHarborTinyQueryHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"sql_text\":\"sample\",\"status\":\"sample\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.PetiteRequete.ListHarborTinyQueryHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/history" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHarborTinyQueryLimits()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"default_timeout_seconds\":-9007199254740993,\"max_timeout_seconds\":9007199254740993,\"min_timeout_seconds\":-9007199254740993}"
        );
        await mock.Client.PetiteRequete.ListHarborTinyQueryLimitsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/limits" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHarborTinyQueryQueries()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"tags\":[\"sample\"],\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"visibility\":\"sample\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.PetiteRequete.ListHarborTinyQueryQueriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHarborTinyQueryQueriesTags()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"tags\":[\"sample\"]}");
        await mock.Client.PetiteRequete.ListHarborTinyQueryQueriesTagsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries/tags" },
            mock.Requests
        );
    }

    [Fact]
    public async Task TinyQueryCopilotGenerate()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"model\":\"sample\",\"sql\":\"sample\",\"statement_type\":\"sample\"}"
        );
        await mock.Client.PetiteRequete.TinyQueryCopilotGenerateAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.SqlCopilotRequest>(
                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/tiny-query/copilot/generate" }, mock.Requests);
    }

    [Fact]
    public async Task TinyQueryExecute()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"columns\":[{\"data_type\":\"sample\",\"name\":\"sample\"}],\"execution_time_ms\":9007199254740993,\"has_more\":false,\"query_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rows\":[[{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}]],\"total_rows\":9007199254740993}"
        );
        await mock.Client.PetiteRequete.TinyQueryExecuteAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.ExecuteRequest>(
                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"sql\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/tiny-query/execute" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveTinyQueryHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"status\":\"sample\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"}"
        );
        await mock.Client.PetiteRequete.RetrieveTinyQueryHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task CancelTinyQueryHistory()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.PetiteRequete.CancelTinyQueryHistoryAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateTinyQueryQuery()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"tags\":[\"sample\"],\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"visibility\":\"sample\"}"
        );
        await mock.Client.PetiteRequete.CreateTinyQueryQueryAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSavedQueryRequest>(
                "{\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"title\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/tiny-query/queries" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveTinyQueryQuery()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"tags\":[\"sample\"],\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"visibility\":\"sample\"}"
        );
        await mock.Client.PetiteRequete.RetrieveTinyQueryQueryAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateTinyQueryQuery()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"tags\":[\"sample\"],\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"visibility\":\"sample\"}"
        );
        await mock.Client.PetiteRequete.UpdateTinyQueryQueryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateSavedQueryRequest>("{}")
        );
        Assert.Equal(new[] { "PUT /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteTinyQueryQuery()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.PetiteRequete.DeleteTinyQueryQueryAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task RunTinyQueryQuery()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"columns\":[{\"data_type\":\"sample\",\"name\":\"sample\"}],\"execution_time_ms\":9007199254740993,\"has_more\":false,\"query_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rows\":[[{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}]],\"total_rows\":9007199254740993}"
        );
        await mock.Client.PetiteRequete.RunTinyQueryQueryAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6/run" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveTinyQueryResult()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"has_more\":false,\"rows\":[[{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}]],\"total_rows\":-9007199254740993}"
        );
        await mock.Client.PetiteRequete.RetrieveTinyQueryResultAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/tiny-query/results/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task CreateTinyQueryRun()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"query_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"completed\"}"
        );
        await mock.Client.PetiteRequete.CreateTinyQueryRunAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.ExecuteRequest>(
                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"sql\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/tiny-query/runs" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveTinyQueryRun()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"query_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"completed\"}"
        );
        await mock.Client.PetiteRequete.RetrieveTinyQueryRunAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/tiny-query/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveTinyQuerySchema()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"catalogs\":[{\"catalog_name\":\"sample\",\"schemas\":[{\"schema_name\":\"sample\",\"tables\":[{\"catalog_name\":\"sample\",\"columns\":[{\"data_type\":\"Timestamp\",\"name\":\"sample\"}],\"schema_name\":\"sample\",\"table_name\":\"sample\"}]}]}]}"
        );
        await mock.Client.PetiteRequete.RetrieveTinyQuerySchemaAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/tiny-query/schema/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }
}
