// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class GitHubRunnersTests
{
    [Fact]
    public async Task ListOrganizationGithubConnections()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"base_url\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"sample\",\"name\":\"sample\"}]"
        );
        await mock.Client.GitHubRunners.ListOrganizationGithubConnectionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationGithubConnection()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"base_url\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"sample\",\"name\":\"sample\"}"
        );
        await mock.Client.GitHubRunners.CreateOrganizationGithubConnectionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateGithubConnectionRequest>(
                "{\"credential\":{\"kind\":\"pat\",\"token\":\"sample\"},\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationGithubConnection()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"base_url\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"sample\",\"name\":\"sample\"}"
        );
        await mock.Client.GitHubRunners.UpdateOrganizationGithubConnectionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateGithubConnectionRequest>(
                "{\"credential\":{\"kind\":\"pat\",\"token\":\"sample\"}}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationGithubConnection()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.GitHubRunners.DeleteOrganizationGithubConnectionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationGithubConnectionTargets()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"can_manage_runners\":false,\"kind\":\"user\",\"login\":\"sample\"}]"
        );
        await mock.Client.GitHubRunners.ListOrganizationGithubConnectionTargetsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name/targets" },
            mock.Requests
        );
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"connection\":\"sample\",\"egress_mode\":\"allowlist\",\"flavor\":{\"kind\":\"s\"},\"github_config_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"max_runners\":-123456789,\"min_runners\":123456789,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"current_runners\":-2147483648,\"failed_runners\":123456789,\"pending_runners\":-2147483648,\"running_runners\":-2147483648}}]"
        );
        await mock.Client.GitHubRunners.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners",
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
            "{\"connection\":\"sample\",\"egress_mode\":\"allowlist\",\"flavor\":{\"kind\":\"s\"},\"github_config_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"max_runners\":-123456789,\"min_runners\":123456789,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"current_runners\":-2147483648,\"failed_runners\":123456789,\"pending_runners\":-2147483648,\"running_runners\":-2147483648}}"
        );
        await mock.Client.GitHubRunners.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateGithubRunnerRequest>(
                "{\"connection\":\"sample\",\"name\":\"sample\",\"scope\":{\"kind\":\"org\",\"login\":\"sample\"}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"connection\":\"sample\",\"egress_mode\":\"allowlist\",\"flavor\":{\"kind\":\"s\"},\"github_config_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"max_runners\":-123456789,\"min_runners\":123456789,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"current_runners\":-2147483648,\"failed_runners\":123456789,\"pending_runners\":-2147483648,\"running_runners\":-2147483648}}"
        );
        await mock.Client.GitHubRunners.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.GitHubRunners.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name",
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
            "{\"connection\":\"sample\",\"egress_mode\":\"allowlist\",\"flavor\":{\"kind\":\"s\"},\"github_config_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"max_runners\":-123456789,\"min_runners\":123456789,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"current_runners\":-2147483648,\"failed_runners\":123456789,\"pending_runners\":-2147483648,\"running_runners\":-2147483648}}"
        );
        await mock.Client.GitHubRunners.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateGithubRunnerRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name",
            },
            mock.Requests
        );
    }
}
