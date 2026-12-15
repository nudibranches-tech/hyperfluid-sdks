// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilProductsTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"changes\":[{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-123456789,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"closed\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"}],\"coverage\":{\"access_not_enforced\":-123456789,\"examples\":-123456789,\"failing\":-123456789,\"not_tested\":123456789,\"passing\":2147483647,\"rules_not_covered\":123456789},\"needs_owner\":true,\"needs_steward\":false,\"parts\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"product\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"path\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":123456789,\"steward_required\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"product\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"product\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":2147483647,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"},\"releases\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"patch\":-2147483648,\"spec_version\":123456789,\"stage\":\"on_staging\",\"status\":\"failed\"}]}"
        );
        await mock.Client.Yggdrasil.Products.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Yggdrasil.Products.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"changes\":[{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-123456789,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"closed\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"}],\"coverage\":{\"access_not_enforced\":-123456789,\"examples\":-123456789,\"failing\":-123456789,\"not_tested\":123456789,\"passing\":2147483647,\"rules_not_covered\":123456789},\"needs_owner\":true,\"needs_steward\":false,\"parts\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"product\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"path\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":123456789,\"steward_required\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"product\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"product\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":2147483647,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"},\"releases\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"patch\":-2147483648,\"spec_version\":123456789,\"stage\":\"on_staging\",\"status\":\"failed\"}]}"
        );
        await mock.Client.Yggdrasil.Products.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateProductRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveArchitecture()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"deployments\":[{\"place\":\"preview\",\"ready\":false}],\"facts\":{\"commit_sha\":\"sample\",\"databases\":[{\"declared_in\":{\"source\":\"release\"},\"engine\":\"sqlite\",\"engine_from\":{\"source\":\"platform\"},\"id\":\"sample\",\"name\":\"sample\",\"part\":\"sample\",\"tables\":[{\"columns\":[{\"added_in\":\"sample\",\"name\":\"sample\"}],\"created_in\":\"sample\",\"name\":\"sample\"}]}],\"issues\":[\"sample\"],\"links\":[{\"declared_in\":{\"source\":\"dockerfile\"},\"from\":\"sample\",\"kind\":\"uses\",\"to\":\"sample\"}],\"migrations\":[{\"name\":\"sample\",\"path\":\"sample\",\"sql\":\"sample\",\"tables\":[\"sample\"]}],\"parts\":[{\"slug\":\"sample\"}],\"resources\":[{\"declared_in\":{\"source\":\"spec\"},\"id\":\"sample\",\"kind\":\"secret\",\"name\":\"sample\",\"part\":\"sample\"}],\"volumes\":[{\"backed_up\":false,\"declared_in\":{\"source\":\"platform\"},\"mount_path\":\"sample\",\"name\":\"sample\",\"part\":\"sample\"}]},\"guardrails\":[{\"findings\":[{\"message\":\"sample\",\"node\":\"sample\",\"refs\":[\"sample\"]}],\"id\":\"I2\",\"status\":\"pass\"}]}"
        );
        await mock.Client.Yggdrasil.Products.RetrieveArchitectureAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/architecture",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveBuilderEgress()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"allowed\":[\"sample\"],\"may_allow\":true}");
        await mock.Client.Yggdrasil.Products.RetrieveBuilderEgressAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateBuilderEgress()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"allowed\":[\"sample\"],\"may_allow\":true}");
        await mock.Client.Yggdrasil.Products.UpdateBuilderEgressAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetBuilderEgressRequest>("{\"fqdns\":[\"sample\"]}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task BuilderEgress()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"allowed\":[\"sample\"],\"may_allow\":true}");
        await mock.Client.Yggdrasil.Products.BuilderEgressAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AllowBuilderEgressRequest>("{\"fqdn\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateChange()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"also\":[{\"step\":\"update_plan\",\"who\":[{\"kind\":\"group\"}]}],\"approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":false,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":true,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"merged\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"modify\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"review_proposals\",\"who\":[{\"kind\":\"user\"}]},\"runs\":[{\"attempt\":2147483647,\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"nothing_to_change\":true,\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"rebased_over\":-123456789,\"status\":\"queued\",\"steps\":[{\"state\":\"todo\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"contained\"}"
        );
        await mock.Client.Yggdrasil.Products.CreateChangeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateChangeRequest>(
                "{\"start_from\":\"current\",\"title\":\"sample\",\"why\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateCheck()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"kind\":\"staging\",\"observation\":{\"foreign\":[\"sample\"],\"ready\":true,\"state\":\"matches\"}}"
        );
        await mock.Client.Yggdrasil.Products.CreateCheckAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/checks",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Describe()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"change_id\":\"00000000-0000-0000-0000-000000000000\",\"number\":123456789}"
        );
        await mock.Client.Yggdrasil.Products.DescribeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DescribeRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDraft()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"changes\":[{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"revert\",\"number\":-123456789,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"closed\",\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"why\":\"sample\"}],\"coverage\":{\"access_not_enforced\":-123456789,\"examples\":-123456789,\"failing\":-123456789,\"not_tested\":123456789,\"passing\":2147483647,\"rules_not_covered\":123456789},\"needs_owner\":true,\"needs_steward\":false,\"parts\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"product\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"path\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":123456789,\"steward_required\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"product\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"product\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":2147483647,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"},\"releases\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"patch\":-2147483648,\"spec_version\":123456789,\"stage\":\"on_staging\",\"status\":\"failed\"}]}"
        );
        await mock.Client.Yggdrasil.Products.UpdateDraftAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetDraftRequest>(
                "{\"change_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/draft",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateEdit()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"change\":{\"also\":[{\"step\":\"fix_build\",\"who\":[{\"kind\":\"user\"}]}],\"approvals\":[{\"approved_at\":\"2023-12-31T23:59:59.999-05:30\",\"approver_id\":\"00000000-0000-0000-0000-000000000000\",\"approver_name\":\"sample\",\"counts\":true,\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-2147483648,\"subject_hash\":\"sample\"}],\"behind\":true,\"blockers\":[\"sample\"],\"can_approve\":[{\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}],\"can_merge\":false,\"change\":{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"base_sha\":\"sample\",\"branch\":\"sample\",\"contributors\":[\"00000000-0000-0000-0000-000000000000\"],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"head_sha\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"fix\",\"number\":-2147483648,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"status\":\"draft\",\"title\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"why\":\"sample\"},\"deltas\":[{\"key\":\"sample\",\"layer\":\"functional\",\"op\":\"remove\"}],\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"issues\":[\"sample\"],\"next\":{\"step\":\"plan\",\"who\":[{\"kind\":\"group\"}]},\"runs\":[{\"attempt\":-123456789,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"nothing_to_change\":true,\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"rebased_over\":-2147483648,\"status\":\"running\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":-9007199254740993,\"tokens_out\":-9007199254740993}],\"scope\":\"cross_boundary\"},\"created\":true}"
        );
        await mock.Client.Yggdrasil.Products.CreateEditAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SpecEditRequest>(
                "{\"edits\":[{\"capability\":\"sample\",\"kind\":\"decision\",\"op\":\"add\"}]}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/edits",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListEvents()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"events\":[{\"actor_kind\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"carried\":[\"00000000-0000-0000-0000-000000000000\"],\"data\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kind\":\"sample\"}],\"truncated\":true}"
        );
        await mock.Client.Yggdrasil.Products.ListEventsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ForgeAccess()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"url\":\"sample\"}");
        await mock.Client.Yggdrasil.Products.ForgeAccessAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ForgeAccessRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/forge-access",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListNextVersions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"spec\":{\"capabilities\":[{\"slug\":\"sample\",\"title\":\"sample\"}]},\"version\":{\"capabilities\":[\"sample\"],\"n\":-123456789,\"title\":\"sample\"}}]"
        );
        await mock.Client.Yggdrasil.Products.ListNextVersionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/next-versions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ExportOpenspec()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await using var body = await mock.Client.Yggdrasil.Products.ExportOpenspecAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal("sample", System.Text.Encoding.UTF8.GetString(await body.ReadAsBytesAsync()));
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/openspec",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrievePeople()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"people\":[{\"roles\":[\"technical_team\"],\"user_id\":\"00000000-0000-0000-0000-000000000000\"}]}"
        );
        await mock.Client.Yggdrasil.Products.RetrievePeopleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/people",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListPreviews()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"app_slug\":\"sample\",\"can_start\":true,\"can_stop\":false,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"change_status\":\"open\",\"number\":-2147483648,\"state\":{\"power\":\"starting\"},\"title\":\"sample\"}]"
        );
        await mock.Client.Yggdrasil.Products.ListPreviewsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/previews",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListResourceKinds()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"kinds\":[{\"attachable\":false,\"config\":[{\"key\":\"sample\",\"what\":\"sample\"}],\"kind\":\"secret\",\"offered\":false,\"removal\":\"retain\",\"summary\":\"sample\"}],\"models\":[{\"id\":\"sample\",\"platform_hosted\":false,\"purposes\":[\"sample\"]}],\"name_prefix\":\"sample\"}"
        );
        await mock.Client.Yggdrasil.Products.ListResourceKindsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-kinds",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveSpec()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"capabilities\":[{\"name\":\"sample\"}],\"commit_sha\":\"sample\",\"drift\":[\"sample\"],\"edges\":[{\"from\":\"sample\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"examples\":[{\"evidence\":\"failing\",\"id\":\"sample\",\"state\":\"checked\"}],\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"interfaces\":[{\"document\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"key\":\"sample\",\"version\":\"sample\",\"visibility\":\"group\"}],\"issues\":[\"sample\"],\"items\":[{\"hash\":\"sample\",\"key\":\"sample\",\"layer\":\"technical\",\"path\":\"sample\",\"title\":\"sample\"}],\"origins\":[{\"history\":[{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"op\":\"remove\",\"version\":-2147483648}],\"key\":\"sample\"}],\"parts\":[{\"part\":{\"kind\":\"service\",\"name\":\"sample\",\"path\":\"sample\",\"slug\":\"sample\"},\"spec\":{}}],\"resources\":[{\"id\":\"sample\",\"kind\":\"postgres\",\"name\":\"sample\",\"part\":\"sample\"}],\"spec\":{},\"spec_hash\":\"sample\",\"versions\":[-2147483648]}"
        );
        await mock.Client.Yggdrasil.Products.RetrieveSpecAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/spec",
            },
            mock.Requests
        );
    }
}
