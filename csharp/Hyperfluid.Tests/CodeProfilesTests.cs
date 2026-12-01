// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CodeProfilesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"can_edit\":false,\"display_name\":\"sample\",\"name\":\"sample\",\"network\":{},\"secrets\":[{\"name\":\"sample\",\"secret\":{\"name\":\"sample\"}}],\"sharing\":\"personal\",\"variables\":[{\"name\":\"sample\",\"value\":\"sample\"}]}]"
        );
        await mock.Client.Code.Profiles.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles",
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
            "{\"can_edit\":false,\"display_name\":\"sample\",\"name\":\"sample\",\"network\":{},\"secrets\":[{\"name\":\"sample\",\"secret\":{\"name\":\"sample\"}}],\"sharing\":\"personal\",\"variables\":[{\"name\":\"sample\",\"value\":\"sample\"}]}"
        );
        await mock.Client.Code.Profiles.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpsertCodeProfileRequest>(
                "{\"display_name\":\"sample\",\"network\":{},\"sharing\":\"personal\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles",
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
            "{\"can_edit\":false,\"display_name\":\"sample\",\"name\":\"sample\",\"network\":{},\"secrets\":[{\"name\":\"sample\",\"secret\":{\"name\":\"sample\"}}],\"sharing\":\"personal\",\"variables\":[{\"name\":\"sample\",\"value\":\"sample\"}]}"
        );
        await mock.Client.Code.Profiles.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name",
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
            "{\"can_edit\":false,\"display_name\":\"sample\",\"name\":\"sample\",\"network\":{},\"secrets\":[{\"name\":\"sample\",\"secret\":{\"name\":\"sample\"}}],\"sharing\":\"personal\",\"variables\":[{\"name\":\"sample\",\"value\":\"sample\"}]}"
        );
        await mock.Client.Code.Profiles.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.UpsertCodeProfileRequest>(
                "{\"display_name\":\"sample\",\"network\":{},\"sharing\":\"personal\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Code.Profiles.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name",
            },
            mock.Requests
        );
    }
}
