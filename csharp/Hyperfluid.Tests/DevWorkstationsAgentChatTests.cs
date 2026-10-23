// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAgentChatTests
{
    [Fact]
    public async Task ListDevWorkstationAgentCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"default_system_prompt\":\"sample\",\"description\":\"sample\",\"id\":\"sample\",\"layout\":\"sample\",\"name\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/catalog" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentFiles()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"name\":\"sample\",\"path\":\"sample\"}]");
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentFilesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentModels()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"sample\",\"label\":\"sample\",\"provider\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentModelsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/models" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentModes()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"description\":\"sample\",\"mode\":\"sample\",\"name\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentModesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/modes" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentPermissions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"sample\",\"id\":\"sample\",\"resources\":[\"sample\"],\"session_id\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentPermissionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permissions" },
            mock.Requests
        );
    }
}
