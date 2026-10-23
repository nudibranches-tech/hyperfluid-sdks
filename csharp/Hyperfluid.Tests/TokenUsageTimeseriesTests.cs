// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class TokenUsageTimeseriesTests
{
    [Fact]
    public async Task ListByModel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"input_tokens\":-9007199254740993,\"model\":\"sample\",\"output_tokens\":-9007199254740993,\"ts\":9007199254740993}]"
        );
        await mock.Client.TokenUsage.Timeseries.ListByModelAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-model",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListByPrincipal()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"input_tokens\":-9007199254740993,\"output_tokens\":9007199254740993,\"principal_id\":\"sample\",\"principal_type\":\"sample\",\"ts\":-9007199254740993}]"
        );
        await mock.Client.TokenUsage.Timeseries.ListByPrincipalAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-principal",
            },
            mock.Requests
        );
    }
}
