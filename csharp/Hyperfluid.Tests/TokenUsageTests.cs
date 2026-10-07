// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class TokenUsageTests
{
    [Fact]
    public async Task ListByModel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"input_tokens\":-9007199254740993,\"model\":\"sample\",\"output_tokens\":-9007199254740993,\"request_count\":9007199254740993}]"
        );
        await mock.Client.TokenUsage.ListByModelAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/by-model" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListByPrincipal()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"input_tokens\":-9007199254740993,\"output_tokens\":9007199254740993,\"principal_id\":\"sample\",\"principal_type\":\"sample\",\"request_count\":-9007199254740993}]"
        );
        await mock.Client.TokenUsage.ListByPrincipalAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/by-principal",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveReport()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await mock.Client.TokenUsage.RetrieveReportAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/report.pdf" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveSummary()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"input_tokens\":-9007199254740993,\"output_tokens\":9007199254740993,\"request_count\":-9007199254740993,\"total_tokens\":9007199254740993}"
        );
        await mock.Client.TokenUsage.RetrieveSummaryAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/summary" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListTimeseriesByModel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"input_tokens\":-9007199254740993,\"model\":\"sample\",\"output_tokens\":-9007199254740993,\"ts\":9007199254740993}]"
        );
        await mock.Client.TokenUsage.ListTimeseriesByModelAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-model",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListTimeseriesByPrincipal()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"input_tokens\":-9007199254740993,\"output_tokens\":9007199254740993,\"principal_id\":\"sample\",\"principal_type\":\"sample\",\"ts\":-9007199254740993}]"
        );
        await mock.Client.TokenUsage.ListTimeseriesByPrincipalAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-principal",
            },
            mock.Requests
        );
    }
}
