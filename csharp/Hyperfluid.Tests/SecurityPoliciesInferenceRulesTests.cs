// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SecurityPoliciesInferenceRulesTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"known_certifications\":[\"sample\"],\"platform_certifications\":[\"sample\"],\"rules\":[{\"default_value\":{\"type\":\"bool\",\"value\":false},\"own_value\":{\"type\":\"bool\",\"value\":true},\"platform_scoped\":true,\"policy\":\"container_apps_git_auto_sync\",\"requires\":[\"crd_docs\"],\"source\":\"organization\",\"value\":{\"type\":\"bool\",\"value\":false}}],\"tag_requirements\":[{\"certifications\":[\"sample\"],\"tag\":\"sample\"}]}"
        );
        await mock.Client.SecurityPolicies.InferenceRules.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"known_certifications\":[\"sample\"],\"platform_certifications\":[\"sample\"],\"rules\":[{\"default_value\":{\"type\":\"bool\",\"value\":false},\"own_value\":{\"type\":\"bool\",\"value\":true},\"platform_scoped\":true,\"policy\":\"container_apps_git_auto_sync\",\"requires\":[\"crd_docs\"],\"source\":\"organization\",\"value\":{\"type\":\"bool\",\"value\":false}}],\"tag_requirements\":[{\"certifications\":[\"sample\"],\"tag\":\"sample\"}]}"
        );
        await mock.Client.SecurityPolicies.InferenceRules.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetInferenceRulesBody>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules" },
            mock.Requests
        );
    }
}
