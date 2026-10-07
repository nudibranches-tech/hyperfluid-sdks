// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsTests
{
    [Fact]
    public async Task ListDevWorkstations()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}]"
        );
        await mock.Client.DevWorkstations.ListDevWorkstationsAsync();
        Assert.Equal(new[] { "GET /api/dev/workstations" }, mock.Requests);
    }

    [Fact]
    public async Task CreateDevWorkstation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}"
        );
        await mock.Client.DevWorkstations.CreateDevWorkstationAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateDevWorkstationRequest>(
                "{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"repo_url\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/dev/workstations" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveDevWorkstation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}"
        );
        await mock.Client.DevWorkstations.RetrieveDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteDevWorkstation()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstations.DeleteDevWorkstationAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateDevWorkstation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}"
        );
        await mock.Client.DevWorkstations.UpdateDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateDevWorkstationRequest>("{}")
        );
        Assert.Equal(new[] { "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveDevWorkstationEgress()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"effective_fqdns\":[\"sample\"],\"network\":{\"allowlists\":[\"sample\"],\"egress_profile\":\"sample\",\"extra_fqdns\":[\"sample\"],\"llm_providers\":[\"sample\"]},\"pending\":false}"
        );
        await mock.Client.DevWorkstations.RetrieveDevWorkstationEgressAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateDevWorkstationNetwork()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"effective_fqdns\":[\"sample\"],\"network\":{\"allowlists\":[\"sample\"],\"egress_profile\":\"sample\",\"extra_fqdns\":[\"sample\"],\"llm_providers\":[\"sample\"]},\"pending\":false}"
        );
        await mock.Client.DevWorkstations.UpdateDevWorkstationNetworkAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateDevWorkstationNetworkRequest>("{}")
        );
        Assert.Equal(
            new[] { "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/network" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationSkillRegistries()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"skill_registries\":[{\"name\":\"sample\"}]}");
        await mock.Client.DevWorkstations.ListDevWorkstationSkillRegistriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDevWorkstationSkillRegistries()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"skill_registries\":[{\"name\":\"sample\"}]}");
        await mock.Client.DevWorkstations.UpdateDevWorkstationSkillRegistriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateWorkstationSkillRegistriesRequest>(
                "{\"skill_registries\":[{\"name\":\"sample\"}]}"
            )
        );
        Assert.Equal(
            new[] { "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationTerminals()
    {
        using var mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        await mock.Client.DevWorkstations.ListDevWorkstationTerminalsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteDevWorkstationTerminal()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstations.DeleteDevWorkstationTerminalAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[] { "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDevWorkstationTerminal()
    {
        using var mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        await mock.Client.DevWorkstations.UpdateDevWorkstationTerminalAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.RenameTerminalRequest>("{\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name" },
            mock.Requests
        );
    }
}
