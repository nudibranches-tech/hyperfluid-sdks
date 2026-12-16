// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilStyleTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"can_edit_style\":false,\"can_name_editors\":true,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"border\",\"min\":0.1,\"pass\":true,\"ratio\":0.1}],\"pass\":false},\"contrast_pairs\":[{\"bg\":\"info-surface\",\"fg\":\"text\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-123456789,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":2147483647}"
        );
        await mock.Client.Yggdrasil.Style.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style",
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
            "{\"can_edit_style\":false,\"can_name_editors\":true,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"border\",\"min\":0.1,\"pass\":true,\"ratio\":0.1}],\"pass\":false},\"contrast_pairs\":[{\"bg\":\"info-surface\",\"fg\":\"text\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-123456789,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":2147483647}"
        );
        await mock.Client.Yggdrasil.Style.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SaveStyleDraft>("{\"revision\":-2147483648,\"values\":{}}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateEditors()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"can_edit_style\":false,\"can_name_editors\":true,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"border\",\"min\":0.1,\"pass\":true,\"ratio\":0.1}],\"pass\":false},\"contrast_pairs\":[{\"bg\":\"info-surface\",\"fg\":\"text\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-123456789,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":2147483647}"
        );
        await mock.Client.Yggdrasil.Style.UpdateEditorsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetStyleEditors>("{\"revision\":123456789}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/editors",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Export()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
        );
        await mock.Client.Yggdrasil.Style.ExportAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/export",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"sample\",\"changed_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}]"
        );
        await mock.Client.Yggdrasil.Style.ListHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/history",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Import()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"mapped\":[{\"path\":\"sample\",\"token\":\"sample\"}],\"style\":{\"can_edit_style\":false,\"can_name_editors\":false,\"contrast\":{\"pairs\":[{\"bg\":\"surface-muted\",\"fg\":\"info\",\"min\":0.1,\"pass\":false,\"ratio\":12345.6789012345}],\"pass\":true},\"contrast_pairs\":[{\"bg\":\"surface\",\"fg\":\"on-accent\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-2147483648,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":123456789}}"
        );
        await mock.Client.Yggdrasil.Style.ImportAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ImportStyle>(
                "{\"document\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"revision\":123456789}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/import",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateLogo()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"can_edit_style\":false,\"can_name_editors\":true,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"border\",\"min\":0.1,\"pass\":true,\"ratio\":0.1}],\"pass\":false},\"contrast_pairs\":[{\"bg\":\"info-surface\",\"fg\":\"text\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-123456789,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":2147483647}"
        );
        await mock.Client.Yggdrasil.Style.UpdateLogoAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetStyleLogo>(
                "{\"data_base64\":\"SGVsbG8sIHdvcmxkIQ==\",\"media_type\":\"image/svg+xml\",\"revision\":-2147483648}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/logo",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Publish()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"published_at\":\"2024-03-15T10:30:45.123+02:00\",\"published_by\":\"00000000-0000-0000-0000-000000000000\",\"published_by_name\":\"sample\",\"theme_sha256\":\"sample\",\"version\":2147483647,\"contrast\":{\"pairs\":[{\"bg\":\"success\",\"fg\":\"accent-strong\",\"min\":12345.6789012345,\"pass\":true,\"ratio\":0.1}],\"pass\":true},\"ui_version\":\"sample\",\"values\":{}}"
        );
        await mock.Client.Yggdrasil.Style.PublishAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PublishStyle>("{\"revision\":123456789}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/publish",
            },
            mock.Requests
        );
    }
}
