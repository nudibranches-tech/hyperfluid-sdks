// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FakerCreateTableStructuredTests
{
    [Fact]
    public async Task CreateFakerTableStructured()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"fields\":[{\"field_type\":\"sample\",\"name\":\"sample\"}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.FakerCreateTableStructured.CreateFakerTableStructuredAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateFakerTableStructuredRequest>(
                "{\"fields\":[{\"field_type\":\"sample\",\"name\":\"sample\"}],\"table_name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/structured",
            },
            mock.Requests
        );
    }
}
