// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FlinkSqlSessionsTests
{
    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"session_id\":\"00000000-0000-0000-0000-000000000000\"}"
        );
        await mock.Client.FlinkSql.Sessions.CreateAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Close()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.FlinkSql.Sessions.CloseAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOperationResults()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"columns\":[{\"data_type\":\"sample\",\"name\":\"sample\"}],\"end_of_stream\":true,\"rows\":[[{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}]],\"truncated\":false}"
        );
        await mock.Client.FlinkSql.Sessions.ListOperationResultsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/results",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateStatement()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"operation_id\":\"00000000-0000-0000-0000-000000000000\"}"
        );
        await mock.Client.FlinkSql.Sessions.CreateStatementAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ExecuteFlinkSqlStatementRequest>("{\"statement\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/statements",
            },
            mock.Requests
        );
    }
}
