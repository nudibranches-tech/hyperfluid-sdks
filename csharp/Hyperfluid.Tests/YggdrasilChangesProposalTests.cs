// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilChangesProposalTests
{
    [Fact]
    public async Task Drop()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":false,\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rebased_over\":-2147483648,\"status\":\"succeeded\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Changes.Proposal.DropAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DropProposalRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/proposal/drop",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Keep()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"choices\":[{\"approvals\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789}],\"label\":\"sample\",\"later\":false,\"needs\":[{\"kind\":\"postgres\"}],\"verdict\":[\"sample\"]}],\"outcome\":\"building\"}"
        );
        await mock.Client.Yggdrasil.Changes.Proposal.KeepAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.KeepProposalRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/proposal/keep",
            },
            mock.Requests
        );
    }
}
