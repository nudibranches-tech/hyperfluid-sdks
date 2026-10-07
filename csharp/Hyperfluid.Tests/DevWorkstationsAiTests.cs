// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAiTests
{
    [Fact]
    public async Task EditDevWorkstation()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"edited_code\":\"sample\",\"model\":\"sample\"}");
        await mock.Client.DevWorkstationsAi.EditDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AiEditRequest>(
                "{\"instruction\":\"sample\",\"selection\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai/edit" },
            mock.Requests
        );
    }
}
