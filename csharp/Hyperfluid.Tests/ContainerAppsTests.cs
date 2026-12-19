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
            "{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ram_mib\":-123456789,\"replicas\":-2147483648,\"slug\":\"sample\",\"storage_gib\":123456789,\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"updated_ready_replicas\":-123456789,\"updated_replicas\":2147483647,\"vcpu_millis\":123456789}"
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
            "{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ram_mib\":-123456789,\"replicas\":-2147483648,\"slug\":\"sample\",\"storage_gib\":123456789,\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"updated_ready_replicas\":-123456789,\"updated_replicas\":2147483647,\"vcpu_millis\":123456789}"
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
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ram_mib\":-123456789,\"replicas\":-2147483648,\"slug\":\"sample\",\"storage_gib\":123456789,\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"updated_ready_replicas\":-123456789,\"updated_replicas\":2147483647,\"vcpu_millis\":123456789}]"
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

    [Fact]
    public async Task ListOrgHarborExternalNetworks()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"external_networks\":[{\"destinations\":[{\"cidr\":\"sample\",\"description\":\"sample\",\"name\":\"sample\",\"ports\":[{\"port\":-2147483648,\"protocol\":\"sample\"}]}],\"name\":\"sample\",\"ready\":false,\"subnet\":\"sample\"}]}"
        );
        await mock.Client.ContainerApps.ListOrgHarborExternalNetworksAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/external-networks",
            },
            mock.Requests
        );
    }
}
