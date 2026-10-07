// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class WorkstationTemplatesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"name\":\"sample\",\"scope\":\"user\",\"tooling\":[{\"manager\":\"sample\",\"name\":\"sample\"}],\"version\":\"sample\"}]"
        );
        await mock.Client.WorkstationTemplates.ListAsync();
        Assert.Equal(new[] { "GET /api/workstation-templates" }, mock.Requests);
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"name\":\"sample\",\"scope\":\"user\",\"tooling\":[{\"manager\":\"sample\",\"name\":\"sample\"}],\"version\":\"sample\"}"
        );
        await mock.Client.WorkstationTemplates.CreateAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateWorkstationTemplateRequest>(
                "{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"scope\":\"user\",\"version\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/workstation-templates" }, mock.Requests);
    }

    [Fact]
    public async Task ListVettedBases()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"image\":\"sample\"}]");
        await mock.Client.WorkstationTemplates.ListVettedBasesAsync();
        Assert.Equal(new[] { "GET /api/workstation-templates/vetted-bases" }, mock.Requests);
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"name\":\"sample\",\"scope\":\"user\",\"tooling\":[{\"manager\":\"sample\",\"name\":\"sample\"}],\"version\":\"sample\"}"
        );
        await mock.Client.WorkstationTemplates.RetrieveAsync("name");
        Assert.Equal(new[] { "GET /api/workstation-templates/name" }, mock.Requests);
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"name\":\"sample\",\"scope\":\"user\",\"tooling\":[{\"manager\":\"sample\",\"name\":\"sample\"}],\"version\":\"sample\"}"
        );
        await mock.Client.WorkstationTemplates.UpdateAsync(
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateWorkstationTemplateRequest>("{}")
        );
        Assert.Equal(new[] { "PUT /api/workstation-templates/name" }, mock.Requests);
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.WorkstationTemplates.DeleteAsync("name");
        Assert.Equal(new[] { "DELETE /api/workstation-templates/name" }, mock.Requests);
    }
}
