// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ContainerAppsTests
{
    [Fact]
    public async Task ListCaasResourceTiers()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"tiers\":[{\"bonus_cpu_millis\":-9007199254740993,\"cpu_limit_millis\":-9007199254740993,\"cpu_request_millis\":9007199254740993,\"entitlement_cpu_millis\":9007199254740993,\"memory\":\"sample\",\"tier\":\"nano\"}]}"
        );
        await mock.Client.ContainerApps.ListCaasResourceTiersAsync();
        Assert.Equal(new[] { "GET /api/v1/caas/resource-tiers" }, mock.Requests);
    }

    [Fact]
    public async Task TestOciLogin()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"ok\":true}");
        await mock.Client.ContainerApps.TestOciLoginAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TestOciLoginRequestBody>(
                "{\"password\":\"sample\",\"registry_url\":\"sample\",\"username\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-oci-login" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ram_mib\":-2147483648,\"replicas\":-123456789,\"slug\":\"sample\",\"storage_gib\":2147483647,\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_ready_replicas\":-2147483648,\"updated_replicas\":-123456789,\"vcpu_millis\":2147483647}"
        );
        await mock.Client.ContainerApps.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ram_mib\":-2147483648,\"replicas\":-123456789,\"slug\":\"sample\",\"storage_gib\":2147483647,\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_ready_replicas\":-2147483648,\"updated_replicas\":-123456789,\"vcpu_millis\":2147483647}"
        );
        await mock.Client.ContainerApps.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchContainerAppRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_refs\":[{\"bucket_name\":\"sample\",\"env_var_name\":\"sample\",\"field\":\"accessKeyId\"}],\"custom_domains\":[{\"fqdn\":\"sample\",\"tls_mode\":\"sample\"}],\"enabled\":true,\"env\":[{\"name\":\"sample\",\"value\":\"sample\"}],\"expose_to_internet\":false,\"file_mounts\":[{\"mount_path\":\"sample\",\"source\":{\"type\":\"Inline\",\"content\":\"sample\"}}],\"image_pull_secrets\":[\"sample\"],\"image_repository\":\"sample\",\"image_tag\":\"sample\",\"persistence\":[{\"mount_path\":\"sample\",\"name\":\"sample\",\"size\":\"sample\"}],\"ports\":[{\"container_port\":2147483647,\"primary\":true,\"protocol\":\"UDP\"}],\"replicas\":123456789,\"resource_mode\":\"manual\",\"resource_version\":\"sample\",\"secret_refs\":[{\"env_var_name\":\"sample\",\"secret_name\":\"sample\"}],\"tag_is_floating\":true}"
        );
        await mock.Client.ContainerApps.RetrieveCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerApps.DeleteCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerApps.UpdateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchContainerAppCrdRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CrdRestart()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerApps.CrdRestartAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd/restart",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListLogs()
    {
        using var mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        await using var stream = await mock.Client.ContainerApps.ListLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListPods()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"image\":\"sample\",\"name\":\"sample\",\"phase\":\"sample\",\"ready\":false,\"restarts\":2147483647}]"
        );
        await mock.Client.ContainerApps.ListPodsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListPodLogs()
    {
        using var mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        await using var stream = await mock.Client.ContainerApps.ListPodLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pod_name"
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods/pod_name/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ram_mib\":-2147483648,\"replicas\":-123456789,\"slug\":\"sample\",\"storage_gib\":2147483647,\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_ready_replicas\":-2147483648,\"updated_replicas\":-123456789,\"vcpu_millis\":2147483647}]"
        );
        await mock.Client.ContainerApps.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerApps.CreateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateContainerAppCrdRequestBody>(
                "{\"enabled\":false,\"image_repository\":\"sample\",\"image_tag\":\"sample\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task TestImagePull()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"ok\":true}");
        await mock.Client.ContainerApps.TestImagePullAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TestImagePullRequestBody>(
                "{\"image_repository\":\"sample\",\"image_tag\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-image-pull",
            },
            mock.Requests
        );
    }
}
