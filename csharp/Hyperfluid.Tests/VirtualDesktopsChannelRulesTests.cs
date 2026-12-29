// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class VirtualDesktopsChannelRulesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ceiling\":{\"clipboard_max_bytes\":-9007199254740993,\"families\":[{\"allowed\":false,\"family\":\"display\"}],\"file_max_bytes\":9007199254740993},\"effective\":{\"clipboard_max_bytes\":-9007199254740993,\"file_max_bytes\":-9007199254740993,\"rights\":[\"drive_to_host\"]},\"revision\":-9007199254740993,\"rule\":{\"limits\":{},\"rights\":[\"file_from_host\"]}}"
        );
        await mock.Client.VirtualDesktops.ChannelRules.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ceiling\":{\"clipboard_max_bytes\":-9007199254740993,\"families\":[{\"allowed\":false,\"family\":\"display\"}],\"file_max_bytes\":9007199254740993},\"effective\":{\"clipboard_max_bytes\":-9007199254740993,\"file_max_bytes\":-9007199254740993,\"rights\":[\"drive_to_host\"]},\"revision\":-9007199254740993,\"rule\":{\"limits\":{},\"rights\":[\"file_from_host\"]}}"
        );
        await mock.Client.VirtualDesktops.ChannelRules.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PutVirtualDesktopChannelRulesBody>(
                "{\"revision\":9007199254740993,\"rights\":[\"clipboard_from_host\"]}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules" },
            mock.Requests
        );
    }
}
