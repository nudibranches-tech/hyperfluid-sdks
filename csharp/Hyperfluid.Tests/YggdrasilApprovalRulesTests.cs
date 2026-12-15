// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilApprovalRulesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"basis_version\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"reason\":\"sample\",\"seeded\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-123456789,\"when\":{\"type\":\"external\"}}]"
        );
        await mock.Client.Yggdrasil.ApprovalRules.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules",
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
            "{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"basis_version\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"reason\":\"sample\",\"seeded\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-123456789,\"when\":{\"type\":\"external\"}}"
        );
        await mock.Client.Yggdrasil.ApprovalRules.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RuleDraft>(
                "{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"reason\":\"sample\",\"when\":{\"type\":\"external\"}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Evaluate()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"facts\":{\"models\":[{\"external\":true,\"resource\":\"sample\"}],\"monthly_credits\":9007199254740993,\"resources\":[{\"id\":\"sample\",\"kind\":\"bucket\"}]},\"needed\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789}],\"partial\":true,\"rules\":[{\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":-123456789}]}"
        );
        await mock.Client.Yggdrasil.ApprovalRules.EvaluateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.EvaluateRulesRequest>(
                "{\"from\":\"draft\",\"spec\":{\"capabilities\":[{\"slug\":\"sample\",\"title\":\"sample\"}]}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/evaluate",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"deleted\",\"at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"version\":123456789}]"
        );
        await mock.Client.Yggdrasil.ApprovalRules.ListHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/history",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"basis_version\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"reason\":\"sample\",\"seeded\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-123456789,\"when\":{\"type\":\"external\"}}"
        );
        await mock.Client.Yggdrasil.ApprovalRules.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateRuleRequest>(
                "{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"reason\":\"sample\",\"when\":{\"type\":\"external\"},\"version\":-2147483648}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Yggdrasil.ApprovalRules.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
