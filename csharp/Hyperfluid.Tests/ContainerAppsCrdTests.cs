// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ContainerAppsCrdTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_refs\":[{\"bucket_name\":\"sample\",\"env_var_name\":\"sample\",\"field\":\"bucket\"}],\"custom_domains\":[{\"fqdn\":\"sample\",\"tls_mode\":\"sample\"}],\"enabled\":true,\"env\":[{\"name\":\"sample\",\"value\":\"sample\"}],\"expose_to_internet\":false,\"file_mounts\":[{\"mount_path\":\"sample\",\"source\":{\"type\":\"Inline\",\"content\":\"sample\"}}],\"image_pull_secrets\":[\"sample\"],\"image_repository\":\"sample\",\"image_tag\":\"sample\",\"persistence\":[{\"access\":\"perReplica\",\"mount_path\":\"sample\",\"name\":\"sample\",\"size\":\"sample\"}],\"ports\":[{\"container_port\":2147483647,\"primary\":true,\"protocol\":\"SCTP\"}],\"replicas\":-2147483648,\"resource_mode\":\"advisory\",\"resource_version\":\"sample\",\"secret_refs\":[{\"env_var_name\":\"sample\",\"secret_name\":\"sample\"}],\"tag_is_floating\":true}"
        );
        await mock.Client.ContainerApps.Crd.RetrieveAsync(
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
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerApps.Crd.DeleteAsync(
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
    public async Task Update()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerApps.Crd.UpdateAsync(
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
    public async Task Restart()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerApps.Crd.RestartAsync(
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
    public async Task Create()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ContainerApps.Crd.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateContainerAppCrdRequestBody>(
                "{\"enabled\":true,\"name\":\"sample\"}"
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
}
