// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DecisionsTests
{
    [Fact]
    public async Task DecideModelServing()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"answers\":[{\"index\":-2147483648,\"options\":[{\"label\":\"sample\",\"probability\":12345.6789012345}],\"type\":\"score\"}],\"id\":\"sample\",\"model\":\"sample\",\"object\":\"sample\",\"usage\":{\"decisions\":2147483647,\"prompt_tokens\":-9007199254740993}}"
        );
        await mock.Client.Decisions.DecideModelServingAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.DecisionRequest>(
                "{\"questions\":[{\"question\":\"sample\",\"type\":\"noul\"}],\"state\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name/decisions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DecideSharedModel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"answers\":[{\"index\":-2147483648,\"options\":[{\"label\":\"sample\",\"probability\":12345.6789012345}],\"type\":\"score\"}],\"id\":\"sample\",\"model\":\"sample\",\"object\":\"sample\",\"usage\":{\"decisions\":2147483647,\"prompt_tokens\":-9007199254740993}}"
        );
        await mock.Client.Decisions.DecideSharedModelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.DecisionRequest>(
                "{\"questions\":[{\"question\":\"sample\",\"type\":\"noul\"}],\"state\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions" },
            mock.Requests
        );
    }
}
