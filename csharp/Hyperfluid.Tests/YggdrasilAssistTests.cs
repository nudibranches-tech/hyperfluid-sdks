// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilAssistTests
{
    [Fact]
    public async Task CreateAnswer()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"answer\":\"sample\"}");
        await mock.Client.Yggdrasil.Assist.CreateAnswerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DraftQuestionRequest>(
                "{\"question\":\"sample\",\"sentence\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/answers",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateDraft()
    {
        using var mock = new PerseidMock(
            200,
            "text/event-stream",
            "data: {\"type\":\"capability\",\"purpose\":\"sample\",\"slug\":\"sample\",\"title\":\"sample\"}\n\n"
        );
        await using var stream = await mock.Client.Yggdrasil.Assist.CreateDraftAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DraftRequest>("{\"sentence\":\"sample\"}")
        );
        await foreach (var item in stream)
        {
            Assert.NotNull(item);
        }
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/drafts",
            },
            mock.Requests
        );
    }
}
