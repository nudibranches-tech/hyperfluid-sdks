// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RedTeamSchedulesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"cron\":\"sample\",\"enabled\":true,\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owned_by\":\"00000000-0000-0000-0000-000000000000\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"scope_paths\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.RedTeam.Schedules.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules",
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
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"cron\":\"sample\",\"enabled\":true,\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owned_by\":\"00000000-0000-0000-0000-000000000000\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"scope_paths\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.RedTeam.Schedules.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateRedTeamScheduleRequest>(
                "{\"cron\":\"sample\",\"profile\":\"standard\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules",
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
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"cron\":\"sample\",\"enabled\":true,\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owned_by\":\"00000000-0000-0000-0000-000000000000\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"scope_paths\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.RedTeam.Schedules.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateRedTeamScheduleRequest>(
                "{\"cron\":\"sample\",\"enabled\":false,\"profile\":\"quick\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.RedTeam.Schedules.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
