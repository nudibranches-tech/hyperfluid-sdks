// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ListMyVirtualDesktopsResponse;
import cloud.hyperfluid.models.OpenVirtualDesktopSessionResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code virtual_desktops} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class VirtualDesktops {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VirtualDesktops(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The virtual desktops the caller owns in one environment, with whether each can be opened now.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public ListMyVirtualDesktopsResponse list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The virtual desktops the caller owns in one environment, with whether each can be opened now.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListMyVirtualDesktopsResponse list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListMyVirtualDesktopsResponse> exchangeList(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("virtual-desktops")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ListMyVirtualDesktopsResponse.class);
    }

    /**
     * Opens a session on the caller's own desktop.
     *
     * <p>Every check runs first (README 1.8). The session is written and its <code>Authorized
     * </code> audit row acknowledged before the 60-second token is signed; the response carries the
     * one-session guest password and is never cached.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public OpenVirtualDesktopSessionResponse createOrganizationVirtualMachineDesktopSession(
            final UUID organizationId, final UUID instanceId) {
        return createOrganizationVirtualMachineDesktopSession(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * Opens a session on the caller's own desktop.
     *
     * <p>Every check runs first (README 1.8). The session is written and its <code>Authorized
     * </code> audit row acknowledged before the 60-second token is signed; the response carries the
     * one-session guest password and is never cached.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OpenVirtualDesktopSessionResponse createOrganizationVirtualMachineDesktopSession(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeCreateOrganizationVirtualMachineDesktopSession(
                        organizationId, instanceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OpenVirtualDesktopSessionResponse>
            exchangeCreateOrganizationVirtualMachineDesktopSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("desktop-sessions")
                        .build();
        return client.call("POST", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(OpenVirtualDesktopSessionResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The virtual desktops the caller owns in one environment, with whether each can be opened
         * now.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListMyVirtualDesktopsResponse> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The virtual desktops the caller owns in one environment, with whether each can be opened
         * now.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListMyVirtualDesktopsResponse> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return VirtualDesktops.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Opens a session on the caller's own desktop.
         *
         * <p>Every check runs first (README 1.8). The session is written and its <code>Authorized
         * </code> audit row acknowledged before the 60-second token is signed; the response carries
         * the one-session guest password and is never cached.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OpenVirtualDesktopSessionResponse>
                createOrganizationVirtualMachineDesktopSession(
                        final UUID organizationId, final UUID instanceId) {
            return createOrganizationVirtualMachineDesktopSession(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * Opens a session on the caller's own desktop.
         *
         * <p>Every check runs first (README 1.8). The session is written and its <code>Authorized
         * </code> audit row acknowledged before the 60-second token is signed; the response carries
         * the one-session guest password and is never cached.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OpenVirtualDesktopSessionResponse>
                createOrganizationVirtualMachineDesktopSession(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return VirtualDesktops.this
                    .exchangeCreateOrganizationVirtualMachineDesktopSession(
                            organizationId, instanceId, requestOptions)
                    .sendRaw();
        }
    }
}
