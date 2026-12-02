// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ArgoCdApplicationsRevisionsTests
{
    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"auto_sync\":{\"prune\":false,\"self_heal\":false,\"state\":\"paused\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"missing\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"helm\",\"multi_source\":false,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":false}"
        );
        await mock.Client.ArgoCd.Applications.Revisions.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            PerseidMock.Decode<global::Hyperfluid.Models.ArgocdChangeRevisionRequest>("{\"revision\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revision",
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
            "{\"branches\":[\"sample\"],\"current\":\"sample\",\"kind\":\"helm\",\"listable\":true,\"tags\":[\"sample\"],\"versions\":[\"sample\"]}"
        );
        await mock.Client.ArgoCd.Applications.Revisions.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revisions",
            },
            mock.Requests
        );
    }
}
