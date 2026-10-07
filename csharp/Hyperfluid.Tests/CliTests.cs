// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CliTests
{
    [Fact]
    public async Task RetrieveVersion()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"version\":\"sample\"}");
        await mock.Client.Cli.RetrieveVersionAsync();
        Assert.Equal(new[] { "GET /api/v1/cli/version" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadDarwinAarch64()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await mock.Client.Cli.DownloadDarwinAarch64Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-darwin-aarch64" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadDarwinAarch64Sha256()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Cli.DownloadDarwinAarch64Sha256Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-darwin-aarch64.sha256" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadDarwinX86()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await mock.Client.Cli.DownloadDarwinX86Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-darwin-x86_64" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadDarwinX86Sha256()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Cli.DownloadDarwinX86Sha256Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-darwin-x86_64.sha256" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadAarch64()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await mock.Client.Cli.DownloadAarch64Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-linux-aarch64" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadAarch64Sha256()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Cli.DownloadAarch64Sha256Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-linux-aarch64.sha256" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadX86()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await mock.Client.Cli.DownloadX86Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-linux-x86_64" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadX86Sha256()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Cli.DownloadX86Sha256Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-linux-x86_64.sha256" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadWindowsX86()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await mock.Client.Cli.DownloadWindowsX86Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-windows-x86_64.exe" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadWindowsX86Sha256()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Cli.DownloadWindowsX86Sha256Async();
        Assert.Equal(new[] { "GET /downloads/hfctl-windows-x86_64.exe.sha256" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadInstallPs1()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Cli.DownloadInstallPs1Async();
        Assert.Equal(new[] { "GET /downloads/install.ps1" }, mock.Requests);
    }

    [Fact]
    public async Task DownloadInstallSh()
    {
        using var mock = new PerseidMock(200, "text/plain", "sample");
        await mock.Client.Cli.DownloadInstallShAsync();
        Assert.Equal(new[] { "GET /downloads/install.sh" }, mock.Requests);
    }
}
