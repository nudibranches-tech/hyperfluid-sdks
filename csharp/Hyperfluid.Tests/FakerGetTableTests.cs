// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FakerGetTableTests
{
    [Fact]
    public async Task RetrieveDataContainerFakerTable()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"fields\":[{\"field_type\":\"sample\",\"name\":\"sample\"}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}}"
        );
        await mock.Client.FakerGetTable.RetrieveDataContainerFakerTableAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
