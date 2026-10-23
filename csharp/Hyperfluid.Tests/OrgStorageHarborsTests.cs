// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OrgStorageHarborsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"harbor_slug\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"owner_user_ensured\":true,\"quota_gb\":-2147483648,\"ready\":true,\"tenant\":\"sample\",\"tenant_ensured\":false,\"zone_id\":\"sample\"}]"
        );
        await mock.Client.OrgStorage.Harbors.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"harbor_slug\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"owner_user_ensured\":true,\"quota_gb\":-2147483648,\"ready\":true,\"tenant\":\"sample\",\"tenant_ensured\":false,\"zone_id\":\"sample\"}"
        );
        await mock.Client.OrgStorage.Harbors.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
            PerseidMock.Decode<global::Hyperfluid.Models.PatchHarborStorageBindingRequest>("{}")
        );
        Assert.Equal(
            new[] { "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug" },
            mock.Requests
        );
    }
}
