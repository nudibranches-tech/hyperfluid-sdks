// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilTests
{
    [Fact]
    public async Task WakeApp()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"awake\":false}");
        await mock.Client.Yggdrasil.WakeAppAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveHome()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"can_change_settings\":false,\"can_create_team\":true,\"nodes\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"products\":[{\"coverage\":{\"access_not_enforced\":-123456789,\"examples\":-123456789,\"failing\":123456789,\"not_tested\":-2147483648,\"passing\":-2147483648,\"rules_not_covered\":-2147483648},\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"needs_owner\":true,\"open_work\":-123456789,\"slug\":\"sample\"}],\"settings\":{\"preset\":\"organisation\"},\"suggest_solo\":true,\"teams\":[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\"}]}"
        );
        await mock.Client.Yggdrasil.RetrieveHomeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/home",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveInbox()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"kind\":\"sign_off\",\"mine\":true,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"product_name\":\"sample\",\"step\":\"stage\",\"who\":[{\"kind\":\"group\"}]}],\"next\":[{\"kind\":\"failing\",\"mine\":true,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"product_name\":\"sample\",\"step\":\"update_plan\",\"who\":[{\"kind\":\"ai\"}]}],\"unread\":[{\"product_id\":\"00000000-0000-0000-0000-000000000000\",\"product_name\":\"sample\"}]}"
        );
        await mock.Client.Yggdrasil.RetrieveInboxAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/inbox",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdatePlanTask()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"doc\":{\"change_slug\":\"sample\",\"data\":[{\"entity\":\"sample\",\"node\":\"sample\",\"op\":\"retype_field\"}],\"edges\":[{\"from\":\"sample\",\"op\":\"add\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"tasks\":[{\"key\":\"sample\",\"kind\":\"migrate\",\"node\":\"sample\",\"title\":\"sample\"}],\"touched\":[{\"items\":[{\"key\":\"sample\",\"op\":\"add\"}],\"layers\":[\"code\"],\"node\":\"sample\"}],\"v\":-2147483648},\"hash\":\"sample\",\"invariants\":[{\"findings\":[{\"message\":\"sample\",\"node\":\"sample\",\"refs\":[\"sample\"]}],\"id\":\"I2\",\"status\":\"pass\"}],\"notes\":[{\"about\":[\"sample\"],\"id\":\"sample\",\"source\":\"ai\",\"text\":\"sample\"}],\"plan_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":123456789,\"scope\":\"cross_boundary\",\"source\":\"ai\",\"stale\":false,\"tasks\":[{\"executor\":{\"kind\":\"human\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key\":\"sample\",\"status\":\"cancelled\"}]}"
        );
        await mock.Client.Yggdrasil.UpdatePlanTaskAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateTaskRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/plan-tasks/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrievePortfolio()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"apps\":[{\"changing\":false,\"health\":{\"state\":\"down\"},\"model_purposes\":[\"sample\"],\"name\":\"sample\",\"product_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"unread\":false,\"uses\":[\"model\"]}],\"counts\":{\"changing\":-123456789,\"in_use\":-123456789,\"waiting_approval\":-123456789}}"
        );
        await mock.Client.Yggdrasil.RetrievePortfolioAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/portfolio",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveProductDraft()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.Yggdrasil.RetrieveProductDraftAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateProductDraft()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"form\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"saved_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Yggdrasil.UpdateProductDraftAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SaveProductDraftRequest>(
                "{\"form\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteProductDraft()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Yggdrasil.DeleteProductDraftAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveReadiness()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"blocking\":false,\"can_fix\":false,\"code\":\"sample\",\"text\":\"sample\"}],\"ready\":false}"
        );
        await mock.Client.Yggdrasil.RetrieveReadinessAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/readiness",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListTemplates()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"sample\",\"name\":\"sample\",\"parts\":[{\"health\":\"sample\",\"kind\":\"job\",\"name\":\"sample\",\"port\":-2147483648,\"runtime\":\"sample\"}],\"sign_in\":false}]"
        );
        await mock.Client.Yggdrasil.ListTemplatesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/templates",
            },
            mock.Requests
        );
    }
}
