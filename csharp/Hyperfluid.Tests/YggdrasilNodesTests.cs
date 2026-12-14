// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilNodesTests
{
    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"group\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":123456789,\"steward_required\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Yggdrasil.Nodes.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateNodeRequest>(
                "{\"kind\":\"product\",\"name\":\"sample\",\"slug\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Stream()
    {
        using var mock = new PerseidMock(
            200,
            "text/event-stream",
            "data: {\"type\":\"steps\",\"steps\":[\"repository\"]}\n\n"
        );
        await using var stream = await mock.Client.Yggdrasil.Nodes.StreamAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateStreamRequest>(
                "{\"node\":{\"kind\":\"part\",\"name\":\"sample\",\"slug\":\"sample\"}}"
            )
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/stream",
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
            "{\"children\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"needs_owner\":true,\"needs_steward\":false,\"node\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":-123456789,\"steward_required\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"},\"path\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"group\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":2147483647,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.Yggdrasil.Nodes.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Yggdrasil.Nodes.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"children\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"needs_owner\":true,\"needs_steward\":false,\"node\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":-123456789,\"steward_required\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"},\"path\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"group\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":2147483647,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.Yggdrasil.Nodes.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateNodeRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
