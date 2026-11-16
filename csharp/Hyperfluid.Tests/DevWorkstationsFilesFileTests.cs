// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsFilesFileTests
{
    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"hash\":\"sample\"}");
        await mock.Client.DevWorkstationsFiles.File.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.WriteFileRequest>(
                "{\"content\":\"sample\",\"path\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Move()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsFiles.File.MoveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.MoveWorkstationPathRequest>(
                "{\"from\":\"sample\",\"to\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file/move" },
            mock.Requests
        );
    }
}
