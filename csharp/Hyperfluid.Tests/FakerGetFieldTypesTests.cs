// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FakerGetFieldTypesTests
{
    [Fact]
    public async Task ListDataContainersFakerFieldTypes()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"category\":\"sample\",\"description\":\"sample\",\"field_type\":\"sample\",\"name\":\"sample\"}],\"templates\":[{\"fields\":[{\"field_type\":\"sample\",\"name\":\"sample\",\"type_name\":\"sample\"}],\"name\":\"sample\"}]}"
        );
        await mock.Client.FakerGetFieldTypes.ListDataContainersFakerFieldTypesAsync();
        Assert.Equal(new[] { "GET /api/v1/data-containers/faker/field-types" }, mock.Requests);
    }
}
