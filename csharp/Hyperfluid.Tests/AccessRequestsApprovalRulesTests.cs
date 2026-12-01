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
            "{\"rules\":[{\"is_default\":false,\"key\":\"llm_key_limit\",\"required_approvals\":2147483647}]}"
        );
        await mock.Client.AccessRequests.ApprovalRules.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Preset()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"requests\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"kind\":\"endorse\"}],\"can_cancel\":false,\"can_decide\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"feature\",\"state\":\"approved\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"unchanged\":[\"permission\"]}"
        );
        await mock.Client.AccessRequests.ApprovalRules.PresetAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/preset" },
            mock.Requests
        );
    }
}
