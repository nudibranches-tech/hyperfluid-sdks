// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class TerraformRegistryTests
{
    [Fact]
    public async Task RetrieveTerraform()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"providers.v1\":\"sample\"}");
        await mock.Client.TerraformRegistry.RetrieveTerraformAsync();
        Assert.Equal(new[] { "GET /.well-known/terraform.json" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadArtifact()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.TerraformRegistry.DownloadArtifactAsync("version", "filename");
        Assert.Equal(new[] { "GET /downloads/terraform-provider/version/filename" }, mock.Requests);
    }

    [Fact]
    public async Task ListProviderVersions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"versions\":[{\"platforms\":[{\"arch\":\"sample\",\"os\":\"sample\"}],\"protocols\":[\"sample\"],\"version\":\"sample\"}]}"
        );
        await mock.Client.TerraformRegistry.ListProviderVersionsAsync("namespace", "provider_type");
        Assert.Equal(new[] { "GET /v1/providers/namespace/provider_type/versions" }, mock.Requests);
    }

    [Fact]
    public async Task Download()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"arch\":\"sample\",\"download_url\":\"sample\",\"filename\":\"sample\",\"os\":\"sample\",\"protocols\":[\"sample\"],\"shasum\":\"sample\",\"shasums_signature_url\":\"sample\",\"shasums_url\":\"sample\",\"signing_keys\":{\"gpg_public_keys\":[{\"ascii_armor\":\"sample\",\"key_id\":\"sample\"}]}}"
        );
        await mock.Client.TerraformRegistry.DownloadAsync("namespace", "provider_type", "version", "os", "arch");
        Assert.Equal(new[] { "GET /v1/providers/namespace/provider_type/version/download/os/arch" }, mock.Requests);
    }
}
