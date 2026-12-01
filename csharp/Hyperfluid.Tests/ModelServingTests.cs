// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ModelServingTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"config\":{},\"display_name\":\"sample\",\"enabled\":true,\"model_id\":\"sample\",\"model_type\":\"generation\",\"name\":\"sample\",\"ready_replicas\":-123456789,\"resources\":{},\"runtime\":\"encoder\",\"total_replicas\":-123456789}]"
        );
        await mock.Client.ModelServing.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"config\":{},\"display_name\":\"sample\",\"enabled\":true,\"model_id\":\"sample\",\"model_type\":\"generation\",\"name\":\"sample\",\"ready_replicas\":-123456789,\"resources\":{},\"runtime\":\"encoder\",\"total_replicas\":-123456789}"
        );
        await mock.Client.ModelServing.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateModelServingRequest>(
                "{\"display_name\":\"sample\",\"model_id\":\"sample\",\"model_type\":\"generation\",\"runtime\":\"encoder\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveGpuAvailability()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"budget\":-9007199254740993,\"budget_remaining\":9007199254740993,\"entitled\":false,\"fleet_allocatable\":123456789,\"fleet_free\":-2147483648,\"fleet_schedulable_allocatable\":2147483647,\"held\":-9007199254740993,\"max_grantable\":123456789}"
        );
        await mock.Client.ModelServing.RetrieveGpuAvailabilityAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/gpu-availability" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"config\":{},\"display_name\":\"sample\",\"enabled\":true,\"model_id\":\"sample\",\"model_type\":\"generation\",\"name\":\"sample\",\"ready_replicas\":-123456789,\"resources\":{},\"runtime\":\"encoder\",\"total_replicas\":-123456789}"
        );
        await mock.Client.ModelServing.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ModelServing.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        Assert.Equal(
            new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"config\":{},\"display_name\":\"sample\",\"enabled\":true,\"model_id\":\"sample\",\"model_type\":\"generation\",\"name\":\"sample\",\"ready_replicas\":-123456789,\"resources\":{},\"runtime\":\"encoder\",\"total_replicas\":-123456789}"
        );
        await mock.Client.ModelServing.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.PatchModelServingRequest>("{}")
        );
        Assert.Equal(
            new[] { "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name" },
            mock.Requests
        );
    }
}
