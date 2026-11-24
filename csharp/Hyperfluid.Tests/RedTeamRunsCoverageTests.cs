// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RedTeamRunsCoverageTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"coverage_id\":\"sample\",\"status\":\"covered\",\"unit\":{\"attack_class\":\"sample\",\"attempts\":[{\"agent_id\":\"sample\",\"local_checks\":[{\"agent_id\":\"sample\",\"invariant\":\"sample\",\"method\":\"source\",\"result\":\"sample\",\"reviewed_paths\":[\"sample\"]}],\"reassignment_reason\":\"sample\",\"result_fingerprints\":[\"sample\"],\"reviewed_paths\":[\"sample\"],\"status\":\"blocked\",\"unresolved\":[\"sample\"],\"wave\":-123456789}],\"boundary\":\"sample\",\"canonical_refs\":{\"attack_class\":\"sample\",\"boundary\":\"sample\",\"subsystem\":\"sample\",\"surface\":\"sample\"},\"coverage_id\":\"sample\",\"excluded_blocks\":[{\"block\":\"sample\",\"reason\":\"sample\"}],\"local_checks\":[{\"agent_id\":\"sample\",\"invariant\":\"sample\",\"method\":\"local\",\"result\":\"sample\",\"reviewed_paths\":[\"sample\"]}],\"prior_status\":\"prior_needs_validation\",\"result_fingerprints\":[\"sample\"],\"reviewed_paths\":[\"sample\"],\"selected_companion_blocks\":[\"sample\"],\"starting_paths\":[\"sample\"],\"status\":\"candidate\",\"subsystem\":\"sample\",\"surface\":\"sample\",\"unresolved\":[\"sample\"],\"wave\":-2147483648}}]"
        );
        await mock.Client.RedTeam.Runs.Coverage.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/coverage",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveSummary()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"coverage\":{\"blocked\":-123456789,\"candidate\":-2147483648,\"covered\":2147483647,\"deferred\":2147483647,\"in_progress\":-2147483648,\"not_applicable\":123456789,\"out_of_scope\":2147483647,\"planned\":-123456789},\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
        );
        await mock.Client.RedTeam.Runs.Coverage.RetrieveSummaryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/coverage/summary",
            },
            mock.Requests
        );
    }
}
