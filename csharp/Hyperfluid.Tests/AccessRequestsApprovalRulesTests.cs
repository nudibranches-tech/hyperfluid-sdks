// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AccessRequestsApprovalRulesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"rules\":[{\"is_default\":false,\"key\":\"service_account\",\"legacy_default\":true,\"required_approvals\":-2147483648}]}"
        );
        await mock.Client.AccessRequests.ApprovalRules.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"applied_at\":\"2023-12-31T23:59:59.999-05:30\",\"approvals\":123456789,\"rule_key\":\"permission\",\"to\":-123456789}]"
        );
        await mock.Client.AccessRequests.ApprovalRules.ListHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/history" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Preset()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"requests\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"context_recorded\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":2147483647,\"can_cancel\":true,\"can_decide\":false,\"can_narrow\":false,\"can_relinquish\":false,\"can_remind\":false,\"can_renew\":false,\"channel\":\"link\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_approvals\":[{\"approved_at\":\"2023-12-31T23:59:59.999-05:30\",\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_at\":\"2023-12-31T23:59:59.999-05:30\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":false,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"required_approvals\":-123456789,\"rule_key\":\"permission_sensitive\",\"self_endorsed\":true,\"state\":\"pending\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"unchanged\":[\"permission\"]}"
        );
        await mock.Client.AccessRequests.ApprovalRules.PresetAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/preset" },
            mock.Requests
        );
    }
}
