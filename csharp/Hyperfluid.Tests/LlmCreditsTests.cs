// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class LlmCreditsTests
{
    [Fact]
    public async Task ListOrganizationSapienceCredits()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"balance_micro_credits\":-9007199254740993,\"lifetime_granted_micro_credits\":9007199254740993,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.LlmCredits.ListOrganizationSapienceCreditsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationSapienceCreditsBudgets()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"budgets\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"limit_micro_credits\":9007199254740993,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"set_by\":\"platform\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"window\":\"daily\"}]}"
        );
        await mock.Client.LlmCredits.ListOrganizationSapienceCreditsBudgetsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationSapienceCreditsBudgets()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"limit_micro_credits\":9007199254740993,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"set_by\":\"platform\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"window\":\"rolling4h\"}"
        );
        await mock.Client.LlmCredits.UpdateOrganizationSapienceCreditsBudgetsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetKeyBudgetBody>(
                "{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"credits\":9007199254740993,\"window\":\"monthly\"}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationSapienceCreditBudget()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.LlmCredits.DeleteOrganizationSapienceCreditBudgetAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationSapienceCreditsByModel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"models\":[{\"calls\":-9007199254740993,\"model_id\":\"sample\",\"spent_micro_credits\":9007199254740993}]}"
        );
        await mock.Client.LlmCredits.RetrieveOrganizationSapienceCreditsByModelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/by-model" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationSapienceCreditsLedger()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"lines\":[{\"amount_micro_credits\":-9007199254740993,\"balance_after_micro_credits\":9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\"}],\"total\":9007199254740993}"
        );
        await mock.Client.LlmCredits.RetrieveOrganizationSapienceCreditsLedgerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/ledger" },
            mock.Requests
        );
    }
}
