// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AccessRequestsRequestsTests
{
    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateAccessRequestBody>(
                "{\"justification\":\"sample\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}}}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListMine()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"kind\":\"endorse\"}],\"can_cancel\":false,\"can_decide\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"feature\",\"state\":\"approved\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"total\":9007199254740993}"
        );
        await mock.Client.AccessRequests.Requests.ListMineAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/mine" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListToReview()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"kind\":\"endorse\"}],\"can_cancel\":false,\"can_decide\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"feature\",\"state\":\"approved\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"total\":9007199254740993}"
        );
        await mock.Client.AccessRequests.Requests.ListToReviewAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/to-review" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Approve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.ApproveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DecideAccessRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/approve",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Cancel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.CancelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Reject()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.RejectAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RejectAccessRequestBody>("{\"reason\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/reject",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retry()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.RetryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry",
            },
            mock.Requests
        );
    }
}
