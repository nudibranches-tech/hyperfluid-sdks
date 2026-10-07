// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class PostgresqlCreatePostgresqlDataContainerTests
{
    [Fact]
    public async Task CreatePostgresqlDataContainer()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\",\"name\":\"sample\"}"
        );
        await mock.Client.PostgresqlCreatePostgresqlDataContainer.CreatePostgresqlDataContainerAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreatePostgresqlDataContainerRequestBody>(
                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"managed_postgresql_user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/data-containers/postgresql" }, mock.Requests);
    }
}
