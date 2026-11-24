// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class VolumesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"conditions\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"Provisioning\",\"size_gib\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.Volumes.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"conditions\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"Lost\",\"size_gib\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Volumes.CreateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateVolumeCrdRequestBody>(
                "{\"name\":\"sample\",\"size_gib\":-2147483648}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/crd",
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
            "{\"conditions\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"Lost\",\"size_gib\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Volumes.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Volumes.DeleteCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"conditions\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"Lost\",\"size_gib\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Volumes.UpdateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchVolumeCrdRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }
}
