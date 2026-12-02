// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ArgoCdConnectionTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"open_records\":[{\"argo_instance\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"by_name\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"pause\"}],\"project\":\"sample\",\"project_warnings\":[{\"kind\":\"destination_outside_environments\",\"namespace\":\"sample\"}],\"token_last4\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"url\":\"sample\"}"
        );
        await mock.Client.ArgoCd.Connection.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"open_records\":[{\"argo_instance\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"by_name\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"pause\"}],\"project\":\"sample\",\"project_warnings\":[{\"kind\":\"destination_outside_environments\",\"namespace\":\"sample\"}],\"token_last4\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"url\":\"sample\"}"
        );
        await mock.Client.ArgoCd.Connection.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PutArgocdConnectionRequest>(
                "{\"project\":\"sample\",\"url\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ArgoCd.Connection.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Test()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ok\":false,\"project_warnings\":[{\"kind\":\"destination_outside_environments\",\"namespace\":\"sample\"}],\"visible_applications\":-123456789}"
        );
        await mock.Client.ArgoCd.Connection.TestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TestArgocdConnectionRequest>("{}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection/test" },
            mock.Requests
        );
    }
}
