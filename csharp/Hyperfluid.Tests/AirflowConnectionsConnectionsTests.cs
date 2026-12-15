// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AirflowConnectionsConnectionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"airflow_name\":\"sample\",\"collision\":true,\"conditions\":[{\"status\":\"sample\",\"type_\":\"sample\"}],\"conn_id\":\"sample\",\"connection_type\":\"sample\",\"connectivity_testable\":false,\"name\":\"sample\",\"permission_level_applies\":true,\"phase\":\"sample\",\"resolved_permission_level\":\"sample\",\"spec_observed\":false}]"
        );
        await mock.Client.AirflowConnections.Connections.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"airflow_name\":\"sample\",\"collision\":true,\"conditions\":[{\"status\":\"sample\",\"type_\":\"sample\"}],\"conn_id\":\"sample\",\"connection_type\":\"sample\",\"connectivity_testable\":false,\"name\":\"sample\",\"permission_level_applies\":true,\"phase\":\"sample\",\"resolved_permission_level\":\"sample\",\"spec_observed\":false}"
        );
        await mock.Client.AirflowConnections.Connections.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateAirflowConnectionRequest>("{\"conn_id\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"airflow_name\":\"sample\",\"collision\":true,\"conditions\":[{\"status\":\"sample\",\"type_\":\"sample\"}],\"conn_id\":\"sample\",\"connection_type\":\"sample\",\"connectivity_testable\":false,\"name\":\"sample\",\"permission_level_applies\":true,\"phase\":\"sample\",\"resolved_permission_level\":\"sample\",\"spec_observed\":false}"
        );
        await mock.Client.AirflowConnections.Connections.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "connection_name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AirflowConnections.Connections.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "connection_name"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AirflowConnections.Connections.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "connection_name",
            PerseidMock.Decode<global::Hyperfluid.Models.PatchAirflowConnectionRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateAirflowS3Session()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access_key_id\":\"sample\",\"endpoint\":\"sample\",\"region\":\"sample\",\"secret_access_key\":\"sample\",\"session_token\":\"sample\"}"
        );
        await mock.Client.AirflowConnections.Connections.CreateAirflowS3SessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "connection_name"
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name/s3-session",
            },
            mock.Requests
        );
    }
}
