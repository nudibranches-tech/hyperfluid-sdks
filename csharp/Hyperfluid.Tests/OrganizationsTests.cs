// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OrganizationsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"slug\":\"sample\"}]"
        );
        await mock.Client.Organizations.ListAsync();
        Assert.Equal(new[] { "GET /api/v1/organizations" }, mock.Requests);
    }

    [Fact]
    public async Task CreateCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Organizations.CreateCrdAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateOrganizationRequestBody>(
                "{\"name\":\"sample\",\"slug\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/organizations/crd" }, mock.Requests);
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"slug\":\"sample\"}"
        );
        await mock.Client.Organizations.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Organizations.DeleteCrdAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateLogsRetention()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"slug\":\"sample\"}"
        );
        await mock.Client.Organizations.UpdateLogsRetentionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetOrganizationLogsRetentionRequestBody>("{}")
        );
        Assert.Equal(
            new[] { "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs-retention" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOverview()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ai_agents\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"app_instances\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"catalogs\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"container_apps\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"dashboards\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"databases\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"dev_workstations\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"key_value_caches\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"message_queues\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"model_servings\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"nextflow\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"pipelines\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"rabbitmqs\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"registry_projects\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"sql_clusters\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false}}"
        );
        await mock.Client.Organizations.RetrieveOverviewAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview" },
            mock.Requests
        );
    }
}
