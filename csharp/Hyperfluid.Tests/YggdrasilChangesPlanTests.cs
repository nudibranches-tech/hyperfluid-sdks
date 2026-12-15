// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilChangesPlanTests
{
    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"doc\":{\"change_slug\":\"sample\",\"data\":[{\"entity\":\"sample\",\"node\":\"sample\",\"op\":\"retype_field\"}],\"edges\":[{\"from\":\"sample\",\"op\":\"add\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"tasks\":[{\"key\":\"sample\",\"kind\":\"migrate\",\"node\":\"sample\",\"title\":\"sample\"}],\"touched\":[{\"items\":[{\"key\":\"sample\",\"op\":\"add\"}],\"layers\":[\"code\"],\"node\":\"sample\"}],\"v\":-2147483648},\"hash\":\"sample\",\"invariants\":[{\"findings\":[{\"message\":\"sample\",\"node\":\"sample\",\"refs\":[\"sample\"]}],\"id\":\"I2\",\"status\":\"pass\"}],\"notes\":[{\"about\":[\"sample\"],\"id\":\"sample\",\"source\":\"ai\",\"text\":\"sample\"}],\"plan_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":123456789,\"scope\":\"cross_boundary\",\"source\":\"ai\",\"stale\":false,\"tasks\":[{\"executor\":{\"kind\":\"human\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key\":\"sample\",\"status\":\"cancelled\"}]}"
        );
        await mock.Client.Yggdrasil.Changes.Plan.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.EditPlanRequest>(
                "{\"doc\":{\"change_slug\":\"sample\",\"data\":[{\"entity\":\"sample\",\"node\":\"sample\",\"op\":\"add_field\"}],\"edges\":[{\"from\":\"sample\",\"op\":\"remove\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"tasks\":[{\"key\":\"sample\",\"kind\":\"migrate\",\"node\":\"sample\",\"title\":\"sample\"}],\"touched\":[{\"items\":[{\"key\":\"sample\",\"op\":\"remove\"}],\"layers\":[\"functional\"],\"node\":\"sample\"}],\"v\":123456789},\"expected_hash\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "text/event-stream",
            "data: {\"type\":\"capability\",\"purpose\":\"sample\",\"slug\":\"sample\",\"title\":\"sample\"}\n\n"
        );
        await using var stream = await mock.Client.Yggdrasil.Changes.Plan.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.GeneratePlanRequest>("{}")
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Keep()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"doc\":{\"change_slug\":\"sample\",\"data\":[{\"entity\":\"sample\",\"node\":\"sample\",\"op\":\"retype_field\"}],\"edges\":[{\"from\":\"sample\",\"op\":\"add\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"tasks\":[{\"key\":\"sample\",\"kind\":\"migrate\",\"node\":\"sample\",\"title\":\"sample\"}],\"touched\":[{\"items\":[{\"key\":\"sample\",\"op\":\"add\"}],\"layers\":[\"code\"],\"node\":\"sample\"}],\"v\":-2147483648},\"hash\":\"sample\",\"invariants\":[{\"findings\":[{\"message\":\"sample\",\"node\":\"sample\",\"refs\":[\"sample\"]}],\"id\":\"I2\",\"status\":\"pass\"}],\"notes\":[{\"about\":[\"sample\"],\"id\":\"sample\",\"source\":\"ai\",\"text\":\"sample\"}],\"plan_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":123456789,\"scope\":\"cross_boundary\",\"source\":\"ai\",\"stale\":false,\"tasks\":[{\"executor\":{\"kind\":\"human\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key\":\"sample\",\"status\":\"cancelled\"}]}"
        );
        await mock.Client.Yggdrasil.Changes.Plan.KeepAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan/keep",
            },
            mock.Requests
        );
    }
}
