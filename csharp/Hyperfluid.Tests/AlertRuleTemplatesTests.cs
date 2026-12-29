// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AlertRuleTemplatesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"templates\":[{\"comparator\":\"lt\",\"default_for_seconds\":2147483647,\"description\":\"sample\",\"id\":\"sample\",\"panel_id\":\"sample\",\"resource_kind\":\"github_runner_pool\",\"title\":\"sample\"}]}"
        );
        await mock.Client.AlertRuleTemplates.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Instantiate()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"comparator\":\"gt\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"for_seconds\":2147483647,\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"panel_id\":\"sample\",\"resource_kind\":\"hf_key_value_cache\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.AlertRuleTemplates.InstantiateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "template_id",
            PerseidMock.Decode<global::Hyperfluid.Models.InstantiateAlertRuleTemplateBody>(
                "{\"resource_ref\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates/template_id/instantiate",
            },
            mock.Requests
        );
    }
}
