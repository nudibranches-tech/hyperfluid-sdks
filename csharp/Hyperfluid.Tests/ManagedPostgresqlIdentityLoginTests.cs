// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ManagedPostgresqlIdentityLoginTests
{
    [Fact]
    public async Task RetrieveOrganizationManagedPostgresqlIdentityLogin()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allowed_by_rule\":false,\"available\":true,\"database\":\"sample\",\"enabled\":true,\"endpoints\":[{\"host\":\"sample\",\"kind\":\"internal\",\"port\":123456789,\"tls_server_name\":\"sample\"}],\"oauth_client_id\":\"sample\",\"oauth_issuer\":\"sample\",\"oauth_scope\":\"sample\",\"preparing\":true,\"revocation_stale\":false,\"role_state\":\"ready\",\"temporary_password\":{\"available\":false,\"max_minutes\":2147483647,\"state\":\"pending\"}}"
        );
        await mock.Client.ManagedPostgresqlIdentityLogin.RetrieveOrganizationManagedPostgresqlIdentityLoginAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationManagedPostgresqlIdentityLoginEnrollment()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allowed_by_rule\":false,\"available\":true,\"database\":\"sample\",\"enabled\":true,\"endpoints\":[{\"host\":\"sample\",\"kind\":\"internal\",\"port\":123456789,\"tls_server_name\":\"sample\"}],\"oauth_client_id\":\"sample\",\"oauth_issuer\":\"sample\",\"oauth_scope\":\"sample\",\"preparing\":true,\"revocation_stale\":false,\"role_state\":\"ready\",\"temporary_password\":{\"available\":false,\"max_minutes\":2147483647,\"state\":\"pending\"}}"
        );
        await mock.Client.ManagedPostgresqlIdentityLogin.UpdateOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.EnrollIdentityLoginRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationManagedPostgresqlIdentityLoginEnrollment()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ManagedPostgresqlIdentityLogin.DeleteOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationManagedPostgresqlIdentityLoginPassword()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allowed_by_rule\":false,\"available\":true,\"database\":\"sample\",\"enabled\":true,\"endpoints\":[{\"host\":\"sample\",\"kind\":\"internal\",\"port\":123456789,\"tls_server_name\":\"sample\"}],\"oauth_client_id\":\"sample\",\"oauth_issuer\":\"sample\",\"oauth_scope\":\"sample\",\"preparing\":true,\"revocation_stale\":false,\"role_state\":\"ready\",\"temporary_password\":{\"available\":false,\"max_minutes\":2147483647,\"state\":\"pending\"}}"
        );
        await mock.Client.ManagedPostgresqlIdentityLogin.UpdateOrganizationManagedPostgresqlIdentityLoginPasswordAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.IssueTemporaryPasswordRequest>(
                "{\"password_id\":\"00000000-0000-0000-0000-000000000000\",\"scram_verifier\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RevokeManagedPostgresqlTemporaryPassword()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ManagedPostgresqlIdentityLogin.RevokeManagedPostgresqlTemporaryPasswordAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password",
            },
            mock.Requests
        );
    }
}
