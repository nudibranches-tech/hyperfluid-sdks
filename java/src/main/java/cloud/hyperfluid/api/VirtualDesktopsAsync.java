// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ListMyVirtualDesktopsResponse;
import cloud.hyperfluid.models.OpenVirtualDesktopSessionResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code virtual_desktops} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VirtualDesktopsAsync {
    private final VirtualDesktops sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VirtualDesktopsAsync(VirtualDesktops sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<ListMyVirtualDesktopsResponse> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The virtual desktops the caller owns in one environment, with whether each can be opened now.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListMyVirtualDesktopsResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<OpenVirtualDesktopSessionResponse>
            createOrganizationVirtualMachineDesktopSession(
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
     * @return the response body, once received
     */
    public CompletableFuture<OpenVirtualDesktopSessionResponse>
            createOrganizationVirtualMachineDesktopSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationVirtualMachineDesktopSession(
                        organizationId, instanceId, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListMyVirtualDesktopsResponse>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListMyVirtualDesktopsResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OpenVirtualDesktopSessionResponse>>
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OpenVirtualDesktopSessionResponse>>
                createOrganizationVirtualMachineDesktopSession(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationVirtualMachineDesktopSession(
                            organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }
    }
}
