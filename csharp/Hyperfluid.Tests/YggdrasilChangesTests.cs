// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilChangesTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.ApproveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ApproveChangeRequest>(
                "{\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/approvals",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Close()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.CloseAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/close",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateComment()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.CreateCommentAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CommentRequest>("{\"body\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/comments",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveCompare()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ahead\":-2147483648,\"behind\":-2147483648,\"commits\":[{\"author_email\":\"alice@example.com\",\"author_name\":\"sample\",\"console_write\":false,\"message\":\"sample\",\"sha\":\"sample\",\"subject\":\"sample\"}],\"files\":[{\"path\":\"sample\",\"status\":\"modified\"}],\"head\":\"sample\",\"root\":\"sample\"}"
        );
        await mock.Client.Yggdrasil.Changes.RetrieveCompareAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/compare",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDesign()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"after\":{\"commit_sha\":\"sample\"},\"before\":{\"commit_sha\":\"sample\"},\"change\":{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"number\":-2147483648},\"rows\":[{\"changed\":true,\"findings_fixed\":[{\"check\":\"sample\",\"message\":\"sample\"}],\"findings_new\":[{\"check\":\"sample\",\"message\":\"sample\"}],\"screen_id\":\"sample\",\"screen_key\":\"sample\",\"state\":\"sample\",\"status\":\"unchanged\",\"width\":123456789}],\"screens\":[{\"id\":\"sample\",\"key\":\"sample\",\"title\":\"sample\"}]}"
        );
        await mock.Client.Yggdrasil.Changes.RetrieveDesignAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/design",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Merge()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.MergeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/merge",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task PreviewDraft()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.Yggdrasil.Changes.PreviewDraftAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/draft",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task PreviewFrame()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"checked_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        await mock.Client.Yggdrasil.Changes.PreviewFrameAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/frame",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task PreviewStart()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"app_slug\":\"sample\",\"can_start\":true,\"can_stop\":false,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"change_status\":\"open\",\"number\":-2147483648,\"state\":{\"power\":\"starting\"},\"title\":\"sample\"}"
        );
        await mock.Client.Yggdrasil.Changes.PreviewStartAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/start",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task PreviewStop()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"app_slug\":\"sample\",\"can_start\":true,\"can_stop\":false,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"change_status\":\"open\",\"number\":-2147483648,\"state\":{\"power\":\"starting\"},\"title\":\"sample\"}"
        );
        await mock.Client.Yggdrasil.Changes.PreviewStopAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/stop",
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
            "{\"blockers\":[\"sample\"],\"can_put_in_use\":true,\"checks\":{\"access_not_enforced\":123456789,\"examples\":-2147483648,\"failing\":123456789,\"not_tested\":-123456789,\"passing\":2147483647,\"rules_not_covered\":-2147483648},\"evaluation\":{\"facts\":{\"models\":[{\"external\":true,\"resource\":\"sample\"}],\"monthly_credits\":9007199254740993,\"resources\":[{\"id\":\"sample\",\"kind\":\"model\"}]},\"needed\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-2147483648}],\"partial\":true,\"rules\":[{\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":-123456789}]},\"gate\":{\"items\":[{\"approved_by\":[{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"name\":\"sample\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"}],\"met\":true,\"needed\":{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789}}],\"subject_hash\":\"sample\"},\"needs\":[\"sample\"]}"
        );
        await mock.Client.Yggdrasil.Changes.RetrieveReadinessAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/readiness",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateRequestChange()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.CreateRequestChangeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RequestChangesRequest>(
                "{\"body\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"subject_hash\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/request-changes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Ship()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"change\":{\"also\":[{\"step\":\"fix_build\",\"who\":[{\"kind\":\"user\"}]}],\"approvals\":[{\"approved_at\":\"2023-12-31T23:59:59.999-05:30\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":true,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-2147483648,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":false,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"00000000-0000-0000-0000-000000000000\"],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"fix\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"draft\",\"title\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"remove\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"plan\",\"who\":[{\"kind\":\"group\"}]},\"runs\":[{\"attempt\":-123456789,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":true,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"taken_over\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":9007199254740993}],\"scope\":\"cross_boundary\"},\"reached\":\"promote\"}"
        );
        await mock.Client.Yggdrasil.Changes.ShipAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/ship",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Submit()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.SubmitAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/submit",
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
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/update",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Withdraw()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.WithdrawAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/withdraw",
            },
            mock.Requests
        );
    }
}
