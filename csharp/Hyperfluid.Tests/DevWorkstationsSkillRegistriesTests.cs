// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsSkillRegistriesTests
{
    [Fact]
    public async Task ListDevHarborSkillRegistries()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"auto_attach\":false,\"has_root_doc\":true,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"harbor\",\"skill_count\":9007199254740993}]"
        );
        await mock.Client.DevWorkstationsSkillRegistries.ListDevHarborSkillRegistriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateDevHarborSkillRegistry()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"auto_attach\":false,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"platform\",\"skills\":[{\"content\":\"sample\",\"name\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsSkillRegistries.CreateDevHarborSkillRegistryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSkillRegistryRequest>("{\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDevHarborSkillRegistryPlatform()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"auto_attach\":false,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"platform\",\"skills\":[{\"content\":\"sample\",\"name\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsSkillRegistries.RetrieveDevHarborSkillRegistryPlatformAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[] { "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/platform/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDevHarborSkillRegistry()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"auto_attach\":false,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"platform\",\"skills\":[{\"content\":\"sample\",\"name\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsSkillRegistries.RetrieveDevHarborSkillRegistryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteDevHarborSkillRegistry()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsSkillRegistries.DeleteDevHarborSkillRegistryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDevHarborSkillRegistry()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"auto_attach\":false,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"platform\",\"skills\":[{\"content\":\"sample\",\"name\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsSkillRegistries.UpdateDevHarborSkillRegistryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateSkillRegistryRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateDevHarborSkillRegistrySkill()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"content\":\"sample\",\"name\":\"sample\"}");
        await mock.Client.DevWorkstationsSkillRegistries.CreateDevHarborSkillRegistrySkillAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSkillRequest>(
                "{\"content\":\"sample\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteDevHarborSkillRegistrySkill()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsSkillRegistries.DeleteDevHarborSkillRegistrySkillAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDevHarborSkillRegistrySkill()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"content\":\"sample\",\"name\":\"sample\"}");
        await mock.Client.DevWorkstationsSkillRegistries.UpdateDevHarborSkillRegistrySkillAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateSkillRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
