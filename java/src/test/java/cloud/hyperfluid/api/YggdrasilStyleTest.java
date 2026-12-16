// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilStyleTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_edit_style\":false,\"can_name_editors\":true,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"border\",\"min\":0.1,\"pass\":true,\"ratio\":0.1}],\"pass\":false},\"contrast_pairs\":[{\"bg\":\"info-surface\",\"fg\":\"text\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-123456789,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":2147483647}");
        mock.client
                .yggdrasil()
                .style()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_edit_style\":false,\"can_name_editors\":true,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"border\",\"min\":0.1,\"pass\":true,\"ratio\":0.1}],\"pass\":false},\"contrast_pairs\":[{\"bg\":\"info-surface\",\"fg\":\"text\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-123456789,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":2147483647}");
        mock.client
                .yggdrasil()
                .style()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SaveStyleDraft.class,
                                "{\"revision\":-2147483648,\"values\":{}}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style"),
                mock.requests);
    }

    @Test
    void updateEditors() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_edit_style\":false,\"can_name_editors\":true,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"border\",\"min\":0.1,\"pass\":true,\"ratio\":0.1}],\"pass\":false},\"contrast_pairs\":[{\"bg\":\"info-surface\",\"fg\":\"text\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-123456789,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":2147483647}");
        mock.client
                .yggdrasil()
                .style()
                .updateEditors(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetStyleEditors.class,
                                "{\"revision\":123456789}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/editors"),
                mock.requests);
    }

    @Test
    void export() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}");
        mock.client
                .yggdrasil()
                .style()
                .export(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/export"),
                mock.requests);
    }

    @Test
    void listHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"sample\",\"changed_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}]");
        mock.client
                .yggdrasil()
                .style()
                .listHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/history"),
                mock.requests);
    }

    @Test
    void importYggdrasilStyle() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"mapped\":[{\"path\":\"sample\",\"token\":\"sample\"}],\"style\":{\"can_edit_style\":false,\"can_name_editors\":false,\"contrast\":{\"pairs\":[{\"bg\":\"surface-muted\",\"fg\":\"info\",\"min\":0.1,\"pass\":false,\"ratio\":12345.6789012345}],\"pass\":true},\"contrast_pairs\":[{\"bg\":\"surface\",\"fg\":\"on-accent\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-2147483648,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":123456789}}");
        mock.client
                .yggdrasil()
                .style()
                .importYggdrasilStyle(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ImportStyle.class,
                                "{\"document\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"revision\":123456789}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/import"),
                mock.requests);
    }

    @Test
    void updateLogo() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_edit_style\":false,\"can_name_editors\":true,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"border\",\"min\":0.1,\"pass\":true,\"ratio\":0.1}],\"pass\":false},\"contrast_pairs\":[{\"bg\":\"info-surface\",\"fg\":\"text\",\"min\":12345.6789012345}],\"defaults\":{\"colors\":{\"alpha\":\"sample\"},\"density_pct\":-123456789,\"font_stack\":\"sample\",\"radius_px\":123456789},\"editors\":{},\"fonts\":[{\"family\":\"sample\"}],\"revision\":2147483647}");
        mock.client
                .yggdrasil()
                .style()
                .updateLogo(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetStyleLogo.class,
                                "{\"data_base64\":\"SGVsbG8sIHdvcmxkIQ==\",\"media_type\":\"image/svg+xml\",\"revision\":-2147483648}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/logo"),
                mock.requests);
    }

    @Test
    void publish() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"published_at\":\"2023-12-31T23:59:59.999-05:30\",\"published_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"published_by_name\":\"sample\",\"theme_sha256\":\"sample\",\"version\":123456789,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"success-surface\",\"min\":-0.000123456789,\"pass\":false,\"ratio\":0.1}],\"pass\":false},\"ui_version\":\"sample\",\"values\":{}}");
        mock.client
                .yggdrasil()
                .style()
                .publish(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PublishStyle.class,
                                "{\"revision\":123456789}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/publish"),
                mock.requests);
    }
}
