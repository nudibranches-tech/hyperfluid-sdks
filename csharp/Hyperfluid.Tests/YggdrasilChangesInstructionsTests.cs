// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilChangesInstructionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"choices\":[{\"approvals\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789}],\"label\":\"sample\",\"later\":true,\"needs\":[{\"kind\":\"secret\"}],\"verdict\":[\"sample\"]}],\"dropped\":2147483647,\"kept\":[\"sample\"],\"pending\":true,\"proposed\":[{\"capability\":\"sample\",\"kind\":\"sample\",\"op\":\"sample\"}],\"state\":\"failed\"}]"
        );
        await mock.Client.Yggdrasil.Changes.Instructions.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions",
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
            "{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"by\":\"00000000-0000-0000-0000-000000000000\",\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"choices\":[{\"approvals\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":2147483647}],\"label\":\"sample\",\"later\":true,\"needs\":[{\"kind\":\"secret\"}],\"verdict\":[\"sample\"]}],\"edits\":-123456789,\"id\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"needs_choice\",\"task_keys\":[\"sample\"],\"text\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Yggdrasil.Changes.Instructions.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.InstructRequest>("{\"text\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Choose()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"by\":\"00000000-0000-0000-0000-000000000000\",\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"choices\":[{\"approvals\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":2147483647}],\"label\":\"sample\",\"later\":true,\"needs\":[{\"kind\":\"secret\"}],\"verdict\":[\"sample\"]}],\"edits\":-123456789,\"id\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"needs_choice\",\"task_keys\":[\"sample\"],\"text\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Yggdrasil.Changes.Instructions.ChooseAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ChooseRequest>("{\"choice\":-2147483648}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions/3fa85f64-5717-4562-b3fc-2c963f66afa6/choose",
            },
            mock.Requests
        );
    }
}
