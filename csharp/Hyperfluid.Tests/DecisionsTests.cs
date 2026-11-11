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
            "{\"answers\":{\"alpha\":{\"type\":\"choice\",\"choice\":\"sample\",\"confidence\":0.1,\"probabilities\":{\"alpha\":0.1}}},\"model\":\"sample\",\"usage\":{\"input_tokens\":-9007199254740993,\"output_tokens\":-9007199254740993}}"
        );
        await mock.Client.Decisions.DecideModelServingAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.SystemOneRequest>(
                "{\"questions\":{\"alpha\":{\"type\":\"choice\"}},\"state\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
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
            "{\"answers\":{\"alpha\":{\"type\":\"choice\",\"choice\":\"sample\",\"confidence\":0.1,\"probabilities\":{\"alpha\":0.1}}},\"model\":\"sample\",\"usage\":{\"input_tokens\":-9007199254740993,\"output_tokens\":-9007199254740993}}"
        );
        await mock.Client.Decisions.DecideSharedModelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.SystemOneRequest>(
                "{\"questions\":{\"alpha\":{\"type\":\"choice\"}},\"state\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions" },
            mock.Requests
        );
    }
}
