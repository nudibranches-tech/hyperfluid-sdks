// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AppTemplatesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"singleton\":true,\"spec\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":\"sample\"}]"
        );
        await mock.Client.AppTemplates.ListAsync();
        Assert.Equal(new[] { "GET /api/v1/app-templates" }, mock.Requests);
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"singleton\":true,\"spec\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":\"sample\"}"
        );
        await mock.Client.AppTemplates.RetrieveAsync("name", "version");
        Assert.Equal(new[] { "GET /api/v1/app-templates/name/version" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AppTemplates.RetrieveCrdAsync("name", "version");
        Assert.Equal(new[] { "GET /api/v1/app-templates/name/version/crd" }, mock.Requests);
    }
}
