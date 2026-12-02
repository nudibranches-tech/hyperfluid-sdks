// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ArgoCdApplicationsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"connection\":{\"host\":\"sample\",\"project\":\"sample\",\"project_warnings\":[{\"kind\":\"destination_outside_environments\",\"namespace\":\"sample\"}],\"ui_base_url\":\"sample\"},\"counters\":{\"failing\":-123456789,\"out_of_sync\":-123456789,\"paused\":-123456789,\"synced\":123456789,\"total\":2147483647},\"items\":[{\"auto_sync\":{\"prune\":false,\"self_heal\":true,\"state\":\"manual\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"progressing\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"helm\",\"multi_source\":false,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\"}]}"
        );
        await mock.Client.ArgoCd.Applications.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications",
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
            "{\"auto_sync\":{\"prune\":false,\"self_heal\":false,\"state\":\"paused\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"missing\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"helm\",\"multi_source\":false,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":false}"
        );
        await mock.Client.ArgoCd.Applications.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ArgoCd.Applications.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDiff()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"changes\":[{\"path_segments\":[\"sample\"]}],\"group\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"secret\":true,\"truncated\":false}],\"truncated\":true}"
        );
        await mock.Client.ArgoCd.Applications.RetrieveDiffAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/diff",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Pause()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"auto_sync\":{\"prune\":false,\"self_heal\":false,\"state\":\"paused\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"missing\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"helm\",\"multi_source\":false,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":false}"
        );
        await mock.Client.ArgoCd.Applications.PauseAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            PerseidMock.Decode<global::Hyperfluid.Models.ArgocdPauseRequest>("{\"reason\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/pause",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Refresh()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ArgoCd.Applications.RefreshAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            PerseidMock.Decode<global::Hyperfluid.Models.ArgocdRefreshRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/refresh",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Resume()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"auto_sync\":{\"prune\":false,\"self_heal\":false,\"state\":\"paused\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"missing\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"helm\",\"multi_source\":false,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":false}"
        );
        await mock.Client.ArgoCd.Applications.ResumeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            PerseidMock.Decode<global::Hyperfluid.Models.ArgocdResumeRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/resume",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Sync()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"auto_sync\":{\"prune\":false,\"self_heal\":false,\"state\":\"paused\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"missing\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"helm\",\"multi_source\":false,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":false}"
        );
        await mock.Client.ArgoCd.Applications.SyncAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "app",
            PerseidMock.Decode<global::Hyperfluid.Models.ArgocdSyncRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/sync",
            },
            mock.Requests
        );
    }
}
