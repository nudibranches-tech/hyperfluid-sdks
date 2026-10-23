// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ContainerAppsGitSourceHarborsContainerAppsTests
{
    [Fact]
    public async Task ImageSourceForgejoCredential()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"credential\":\"sample\",\"replaced\":true,\"username\":\"sample\"}"
        );
        await mock.Client.ContainerAppsGitSource.Harbors.ContainerApps.ImageSourceForgejoCredentialAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.LinkForgejoCredentialRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/forgejo-credential",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task PreviewImageSource()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"containers\":[\"sample\"],\"ok\":true}");
        await mock.Client.ContainerAppsGitSource.Harbors.ContainerApps.PreviewImageSourceAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PreviewImageSourceRequest>(
                "{\"source\":{\"credential\":{\"name\":\"sample\",\"type\":\"controlplane\"},\"provider\":\"github\",\"repository\":\"sample\"}}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/preview",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task TestGitCredential()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"ok\":true,\"truncated\":true}");
        await mock.Client.ContainerAppsGitSource.Harbors.ContainerApps.TestGitCredentialAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TestGitCredentialRequest>(
                "{\"credential\":\"sample\",\"provider\":\"gitlab\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/test-credential",
            },
            mock.Requests
        );
    }
}
