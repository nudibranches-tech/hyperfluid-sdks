// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SapienceResourcesTests
{
    [Fact]
    public async Task ListOrganizationSapienceGpuResources()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"nodes\":[{\"allocatable\":-123456789,\"allocated\":-2147483648,\"capacity\":2147483647,\"consumers\":[{\"gpu_count\":123456789,\"redacted\":true}],\"free\":-2147483648,\"gpu_resource_key\":\"sample\",\"node_name\":\"sample\",\"schedulable\":false,\"taints\":[\"sample\"]}],\"summary\":{\"allocated\":-123456789,\"free\":-123456789,\"node_count\":-123456789,\"product_models\":[\"sample\"],\"schedulable_count\":2147483647,\"total\":123456789}}"
        );
        await mock.Client.SapienceResources.ListOrganizationSapienceGpuResourcesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/gpu-resources" },
            mock.Requests
        );
    }
}
