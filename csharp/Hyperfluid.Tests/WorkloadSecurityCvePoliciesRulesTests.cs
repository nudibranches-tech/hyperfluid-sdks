// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class WorkloadSecurityCvePoliciesRulesTests
{
    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"actions\":[\"block_deploy\"],\"alert_level\":\"warning\",\"conditions\":{},\"enabled\":false,\"grace_minutes\":2147483647,\"id\":\"sample\",\"mode\":\"enforce\",\"name\":\"sample\",\"origin\":\"platform\"}"
        );
        await mock.Client.WorkloadSecurity.CvePolicies.Rules.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CveRuleInput>(
                "{\"actions\":[\"block_deploy\"],\"conditions\":{},\"mode\":\"enforce\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"actions\":[\"block_deploy\"],\"alert_level\":\"warning\",\"conditions\":{},\"enabled\":false,\"grace_minutes\":2147483647,\"id\":\"sample\",\"mode\":\"enforce\",\"name\":\"sample\",\"origin\":\"platform\"}"
        );
        await mock.Client.WorkloadSecurity.CvePolicies.Rules.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CveRuleInput>(
                "{\"actions\":[\"block_deploy\"],\"conditions\":{},\"mode\":\"enforce\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.WorkloadSecurity.CvePolicies.Rules.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
