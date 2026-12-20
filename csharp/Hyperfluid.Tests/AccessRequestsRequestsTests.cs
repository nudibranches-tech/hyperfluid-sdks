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
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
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
    public async Task Explain()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"sample\",\"allowed\":true,\"min_role\":\"editor\",\"my_roles_here\":[\"sample\"],\"reason\":\"guardrail_blocked\",\"requestable\":true,\"resource_id\":\"sample\"}]"
        );
        await mock.Client.AccessRequests.Requests.ExplainAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ExplainAccessBody>(
                "{\"checks\":[{\"action\":\"managed_postgresql_backup:delete\"}]}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/explain" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListMine()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"context_recorded\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":2147483647,\"can_cancel\":true,\"can_decide\":false,\"can_narrow\":false,\"can_relinquish\":false,\"can_remind\":false,\"can_renew\":false,\"channel\":\"link\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_approvals\":[{\"approved_at\":\"2023-12-31T23:59:59.999-05:30\",\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_at\":\"2023-12-31T23:59:59.999-05:30\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":false,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"required_approvals\":-123456789,\"rule_key\":\"permission_sensitive\",\"self_endorsed\":true,\"state\":\"pending\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"total\":9007199254740993}"
        );
        await mock.Client.AccessRequests.Requests.ListMineAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/mine" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Preview()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"keys\":[\"sample\"],\"outcome\":\"already_open\",\"required_approvals\":2147483647,\"rule_key\":\"permission_sensitive\",\"sensitive_reasons\":[\"billable\"]}"
        );
        await mock.Client.AccessRequests.Requests.PreviewAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateAccessRequestBody>(
                "{\"justification\":\"sample\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}}}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/preview" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListRegister()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"approvals\":-2147483648,\"approvers\":[{\"account_deleted\":false,\"display\":\"sample\",\"email\":\"alice@example.com\"}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\",\"route\":\"direct\"}]}"
        );
        await mock.Client.AccessRequests.Requests.ListRegisterAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/register" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveSummary()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ending_soon\":[{\"ends_at\":\"2023-12-31T23:59:59.999-05:30\",\"label_key\":\"sample\",\"request_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"scope_path\":\"sample\"}],\"mine_open\":123456789,\"to_review\":123456789,\"to_review_closing_soon\":-2147483648,\"to_review_hidden_need_owner\":2147483647,\"to_review_sensitive\":-123456789}"
        );
        await mock.Client.AccessRequests.Requests.RetrieveSummaryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/summary" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListToReview()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"context_recorded\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":2147483647,\"can_cancel\":true,\"can_decide\":false,\"can_narrow\":false,\"can_relinquish\":false,\"can_remind\":false,\"can_renew\":false,\"channel\":\"link\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_approvals\":[{\"approved_at\":\"2023-12-31T23:59:59.999-05:30\",\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_at\":\"2023-12-31T23:59:59.999-05:30\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":false,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"required_approvals\":-123456789,\"rule_key\":\"permission_sensitive\",\"self_endorsed\":true,\"state\":\"pending\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"total\":9007199254740993}"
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
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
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
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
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
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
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
    public async Task RetrieveImpact()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"impact_hash\":\"sample\",\"keys\":[{\"description\":\"sample\",\"held_by_target\":false,\"key\":\"sample\",\"outlives_access\":true,\"risk_tags\":[\"mints_durable\"]}],\"requester_holds_role\":false,\"role_grew_since_asked\":true,\"roles_are_live\":false,\"rule\":{\"required_now\":-123456789,\"rule_key\":\"quota\",\"sensitive_reasons\":[\"mints_durable\"]},\"scope\":{\"everywhere\":true},\"tag_counts\":{\"alpha\":-2147483648},\"writes\":[{\"effect\":\"makes_permanent\",\"principal\":{\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"principal_type\":\"sample\"}}]}"
        );
        await mock.Client.AccessRequests.Requests.RetrieveImpactAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/impact",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Narrow()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.NarrowAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.NarrowAccessRequestBody>(
                "{\"comment\":\"sample\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/narrow",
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
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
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
    public async Task Relinquish()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.RelinquishAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/relinquish",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Remind()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AccessRequests.Requests.RemindAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/remind",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Renew()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.RenewAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RenewAccessRequestBody>(
                "{\"duration_hours\":-2147483648,\"justification\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Replace()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AccessRequests.Requests.ReplaceAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateAccessRequestBody>(
                "{\"justification\":\"sample\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/replace",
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
            "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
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
