// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DomainVerificationsTests
{
    [Fact]
    public async Task ListOrganizationDomains()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}]"
        );
        await mock.Client.DomainVerifications.ListOrganizationDomainsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains" }, mock.Requests);
    }

    [Fact]
    public async Task CreateOrganizationDomain()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}"
        );
        await mock.Client.DomainVerifications.CreateOrganizationDomainAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateDomainVerificationRequestBody>("{\"apex\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationDomain()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}"
        );
        await mock.Client.DomainVerifications.RetrieveOrganizationDomainAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationDomain()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DomainVerifications.DeleteOrganizationDomainAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RotateTokenOrganizationDomain()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}"
        );
        await mock.Client.DomainVerifications.RotateTokenOrganizationDomainAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/rotate-token",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task VerifyNowOrganizationDomain()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"apex\":\"sample\",\"createdAt\":\"2023-12-31T23:59:59.999-05:30\",\"expectedTxtRecord\":\"sample\",\"expectedTxtValue\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"pending\"}"
        );
        await mock.Client.DomainVerifications.VerifyNowOrganizationDomainAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify-now",
            },
            mock.Requests
        );
    }
}
