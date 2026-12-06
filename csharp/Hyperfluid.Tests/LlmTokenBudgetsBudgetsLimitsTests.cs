// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class LlmTokenBudgetsBudgetsLimitsTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"limits\":[{\"budget_window\":\"month\",\"limit_tokens\":-9007199254740993,\"scope\":\"sample\"}]}"
        );
        await mock.Client.LlmTokenBudgets.Budgets.Limits.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"limits\":[{\"budget_window\":\"month\",\"limit_tokens\":-9007199254740993,\"scope\":\"sample\"}]}"
        );
        await mock.Client.LlmTokenBudgets.Budgets.Limits.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetSelfLimitsRequest>(
                "{\"limits\":[{\"budget_window\":\"month\",\"limit_tokens\":9007199254740993,\"scope\":\"sample\"}]}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits" },
            mock.Requests
        );
    }
}
