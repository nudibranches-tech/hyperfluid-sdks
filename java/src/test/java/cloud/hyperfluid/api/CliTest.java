// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CliTest {

    @Test
    void retrieveVersion() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"version\":\"sample\"}");
        mock.client.cli().retrieveVersion();
        assertEquals(List.of("GET /api/v1/cli/version"), mock.requests);
    }

    @Test
    void downloadDarwinAarch64() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        mock.client.cli().downloadDarwinAarch64();
        assertEquals(List.of("GET /downloads/hfctl-darwin-aarch64"), mock.requests);
    }

    @Test
    void downloadDarwinAarch64Sha256() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.cli().downloadDarwinAarch64Sha256();
        assertEquals(List.of("GET /downloads/hfctl-darwin-aarch64.sha256"), mock.requests);
    }

    @Test
    void downloadDarwinX86() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        mock.client.cli().downloadDarwinX86();
        assertEquals(List.of("GET /downloads/hfctl-darwin-x86_64"), mock.requests);
    }

    @Test
    void downloadDarwinX86Sha256() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.cli().downloadDarwinX86Sha256();
        assertEquals(List.of("GET /downloads/hfctl-darwin-x86_64.sha256"), mock.requests);
    }

    @Test
    void downloadAarch64() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        mock.client.cli().downloadAarch64();
        assertEquals(List.of("GET /downloads/hfctl-linux-aarch64"), mock.requests);
    }

    @Test
    void downloadAarch64Sha256() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.cli().downloadAarch64Sha256();
        assertEquals(List.of("GET /downloads/hfctl-linux-aarch64.sha256"), mock.requests);
    }

    @Test
    void downloadX86() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        mock.client.cli().downloadX86();
        assertEquals(List.of("GET /downloads/hfctl-linux-x86_64"), mock.requests);
    }

    @Test
    void downloadX86Sha256() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.cli().downloadX86Sha256();
        assertEquals(List.of("GET /downloads/hfctl-linux-x86_64.sha256"), mock.requests);
    }

    @Test
    void downloadWindowsX86() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        mock.client.cli().downloadWindowsX86();
        assertEquals(List.of("GET /downloads/hfctl-windows-x86_64.exe"), mock.requests);
    }

    @Test
    void downloadWindowsX86Sha256() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.cli().downloadWindowsX86Sha256();
        assertEquals(List.of("GET /downloads/hfctl-windows-x86_64.exe.sha256"), mock.requests);
    }

    @Test
    void downloadInstallPs1() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.cli().downloadInstallPs1();
        assertEquals(List.of("GET /downloads/install.ps1"), mock.requests);
    }

    @Test
    void downloadInstallSh() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.cli().downloadInstallSh();
        assertEquals(List.of("GET /downloads/install.sh"), mock.requests);
    }
}
