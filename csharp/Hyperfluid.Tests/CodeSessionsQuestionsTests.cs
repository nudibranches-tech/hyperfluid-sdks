// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CodeSessionsQuestionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"sample\",\"questions\":[{\"custom\":false,\"header\":\"sample\",\"multiple\":true,\"options\":[{\"description\":\"sample\",\"label\":\"sample\"}],\"question\":\"sample\"}],\"session_id\":\"sample\"}]"
        );
        await mock.Client.Code.Sessions.Questions.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/questions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Reject()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Code.Sessions.Questions.RejectAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "rid"
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/questions/rid/reject",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Reply()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Code.Sessions.Questions.ReplyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "rid",
            PerseidMock.Decode<global::Hyperfluid.Models.QuestionReplyRequest>("{\"answers\":[[\"sample\"]]}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/questions/rid/reply",
            },
            mock.Requests
        );
    }
}
