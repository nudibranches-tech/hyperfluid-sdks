// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ListMyVirtualDesktopsResponse;
import cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionBody;
import cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionResponse;
import cloud.hyperfluid.models.OpenVirtualDesktopSessionResponse;
import cloud.hyperfluid.models.RenewVirtualDesktopBluewarpSessionResponse;
import cloud.hyperfluid.models.SetVirtualDesktopTransportBody;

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
     * Opens a Bluewarp session on the caller's own desktop.
     *
     * <p>Every check runs first, in the RDP mint's order with the transport steps (build contract
     * 1.9). The session is written and its <code>Authorized</code> audit row acknowledged, the
     * relay ticket registered, and only then the 60-second token signed. The token is bound to the
     * key whose thumbprint the body names and is verified by the desktop's host; there is no
     * username and no password. Never cached.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param openVirtualDesktopBluewarpSessionBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<OpenVirtualDesktopBluewarpSessionResponse>
            createOrganizationVirtualMachineBluewarpSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final OpenVirtualDesktopBluewarpSessionBody
                            openVirtualDesktopBluewarpSessionBody) {
        return createOrganizationVirtualMachineBluewarpSession(
                organizationId,
                instanceId,
                openVirtualDesktopBluewarpSessionBody,
                RequestOptions.none());
    }

    /**
     * Opens a Bluewarp session on the caller's own desktop.
     *
     * <p>Every check runs first, in the RDP mint's order with the transport steps (build contract
     * 1.9). The session is written and its <code>Authorized</code> audit row acknowledged, the
     * relay ticket registered, and only then the 60-second token signed. The token is bound to the
     * key whose thumbprint the body names and is verified by the desktop's host; there is no
     * username and no password. Never cached.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param openVirtualDesktopBluewarpSessionBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OpenVirtualDesktopBluewarpSessionResponse>
            createOrganizationVirtualMachineBluewarpSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final OpenVirtualDesktopBluewarpSessionBody
                            openVirtualDesktopBluewarpSessionBody,
                    final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationVirtualMachineBluewarpSession(
                        organizationId,
                        instanceId,
                        openVirtualDesktopBluewarpSessionBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * Renews the caller's running Bluewarp session.
     *
     * <p>Re-runs the mint's checks (membership and permission by the route's guards; feature,
     * desktop, owner, transport, recording, quarantine here) and signs a token with the same
     * session, key, hard end and host, whose grants can only narrow. A refusal answers its code and
     * the host then ends the session when its lease runs out. Never cached.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RenewVirtualDesktopBluewarpSessionResponse>
            renewOrganizationVirtualMachineBluewarpSession(
                    final UUID organizationId, final UUID instanceId, final UUID sessionId) {
        return renewOrganizationVirtualMachineBluewarpSession(
                organizationId, instanceId, sessionId, RequestOptions.none());
    }

    /**
     * Renews the caller's running Bluewarp session.
     *
     * <p>Re-runs the mint's checks (membership and permission by the route's guards; feature,
     * desktop, owner, transport, recording, quarantine here) and signs a token with the same
     * session, key, hard end and host, whose grants can only narrow. A refusal answers its code and
     * the host then ends the session when its lease runs out. Never cached.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RenewVirtualDesktopBluewarpSessionResponse>
            renewOrganizationVirtualMachineBluewarpSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final UUID sessionId,
                    final RequestOptions requestOptions) {
        return sync.exchangeRenewOrganizationVirtualMachineBluewarpSession(
                        organizationId, instanceId, sessionId, requestOptions)
                .sendAsync();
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

    /**
     * Sets or removes a desktop's transport override.
     *
     * <p>The desktop's owner, or anyone holding <code>virtual_machine:desktop_break_glass</code> on
     * it with a <code>reason</code>. The override must name a transport the rules allow; <code>null
     * </code> removes it. Audited (<code>virtual_desktop_transport</code>) before the write. A
     * running desktop is restarted by the operator to apply it: the same conditional write sets a
     * fresh <code>spec.restartRequest</code> (the caller does not restart it). A stopped desktop
     * moves at its next start; meanwhile the change is reported as <code>pending</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param setVirtualDesktopTransportBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationVirtualMachineDesktopTransport(
            final UUID organizationId,
            final UUID instanceId,
            final SetVirtualDesktopTransportBody setVirtualDesktopTransportBody) {
        return updateOrganizationVirtualMachineDesktopTransport(
                organizationId, instanceId, setVirtualDesktopTransportBody, RequestOptions.none());
    }

    /**
     * Sets or removes a desktop's transport override.
     *
     * <p>The desktop's owner, or anyone holding <code>virtual_machine:desktop_break_glass</code> on
     * it with a <code>reason</code>. The override must name a transport the rules allow; <code>null
     * </code> removes it. Audited (<code>virtual_desktop_transport</code>) before the write. A
     * running desktop is restarted by the operator to apply it: the same conditional write sets a
     * fresh <code>spec.restartRequest</code> (the caller does not restart it). A stopped desktop
     * moves at its next start; meanwhile the change is reported as <code>pending</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param setVirtualDesktopTransportBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationVirtualMachineDesktopTransport(
            final UUID organizationId,
            final UUID instanceId,
            final SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationVirtualMachineDesktopTransport(
                        organizationId, instanceId, setVirtualDesktopTransportBody, requestOptions)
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
         * Opens a Bluewarp session on the caller's own desktop.
         *
         * <p>Every check runs first, in the RDP mint's order with the transport steps (build
         * contract 1.9). The session is written and its <code>Authorized</code> audit row
         * acknowledged, the relay ticket registered, and only then the 60-second token signed. The
         * token is bound to the key whose thumbprint the body names and is verified by the
         * desktop's host; there is no username and no password. Never cached.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param openVirtualDesktopBluewarpSessionBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OpenVirtualDesktopBluewarpSessionResponse>>
                createOrganizationVirtualMachineBluewarpSession(
                        final UUID organizationId,
                        final UUID instanceId,
                        final OpenVirtualDesktopBluewarpSessionBody
                                openVirtualDesktopBluewarpSessionBody) {
            return createOrganizationVirtualMachineBluewarpSession(
                    organizationId,
                    instanceId,
                    openVirtualDesktopBluewarpSessionBody,
                    RequestOptions.none());
        }

        /**
         * Opens a Bluewarp session on the caller's own desktop.
         *
         * <p>Every check runs first, in the RDP mint's order with the transport steps (build
         * contract 1.9). The session is written and its <code>Authorized</code> audit row
         * acknowledged, the relay ticket registered, and only then the 60-second token signed. The
         * token is bound to the key whose thumbprint the body names and is verified by the
         * desktop's host; there is no username and no password. Never cached.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param openVirtualDesktopBluewarpSessionBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OpenVirtualDesktopBluewarpSessionResponse>>
                createOrganizationVirtualMachineBluewarpSession(
                        final UUID organizationId,
                        final UUID instanceId,
                        final OpenVirtualDesktopBluewarpSessionBody
                                openVirtualDesktopBluewarpSessionBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationVirtualMachineBluewarpSession(
                            organizationId,
                            instanceId,
                            openVirtualDesktopBluewarpSessionBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Renews the caller's running Bluewarp session.
         *
         * <p>Re-runs the mint's checks (membership and permission by the route's guards; feature,
         * desktop, owner, transport, recording, quarantine here) and signs a token with the same
         * session, key, hard end and host, whose grants can only narrow. A refusal answers its code
         * and the host then ends the session when its lease runs out. Never cached.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RenewVirtualDesktopBluewarpSessionResponse>>
                renewOrganizationVirtualMachineBluewarpSession(
                        final UUID organizationId, final UUID instanceId, final UUID sessionId) {
            return renewOrganizationVirtualMachineBluewarpSession(
                    organizationId, instanceId, sessionId, RequestOptions.none());
        }

        /**
         * Renews the caller's running Bluewarp session.
         *
         * <p>Re-runs the mint's checks (membership and permission by the route's guards; feature,
         * desktop, owner, transport, recording, quarantine here) and signs a token with the same
         * session, key, hard end and host, whose grants can only narrow. A refusal answers its code
         * and the host then ends the session when its lease runs out. Never cached.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RenewVirtualDesktopBluewarpSessionResponse>>
                renewOrganizationVirtualMachineBluewarpSession(
                        final UUID organizationId,
                        final UUID instanceId,
                        final UUID sessionId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRenewOrganizationVirtualMachineBluewarpSession(
                            organizationId, instanceId, sessionId, requestOptions)
                    .sendRawAsync();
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

        /**
         * Sets or removes a desktop's transport override.
         *
         * <p>The desktop's owner, or anyone holding <code>virtual_machine:desktop_break_glass
         * </code> on it with a <code>reason</code>. The override must name a transport the rules
         * allow; <code>null</code> removes it. Audited (<code>virtual_desktop_transport</code>)
         * before the write. A running desktop is restarted by the operator to apply it: the same
         * conditional write sets a fresh <code>spec.restartRequest</code> (the caller does not
         * restart it). A stopped desktop moves at its next start; meanwhile the change is reported
         * as <code>pending</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param setVirtualDesktopTransportBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>>
                updateOrganizationVirtualMachineDesktopTransport(
                        final UUID organizationId,
                        final UUID instanceId,
                        final SetVirtualDesktopTransportBody setVirtualDesktopTransportBody) {
            return updateOrganizationVirtualMachineDesktopTransport(
                    organizationId,
                    instanceId,
                    setVirtualDesktopTransportBody,
                    RequestOptions.none());
        }

        /**
         * Sets or removes a desktop's transport override.
         *
         * <p>The desktop's owner, or anyone holding <code>virtual_machine:desktop_break_glass
         * </code> on it with a <code>reason</code>. The override must name a transport the rules
         * allow; <code>null</code> removes it. Audited (<code>virtual_desktop_transport</code>)
         * before the write. A running desktop is restarted by the operator to apply it: the same
         * conditional write sets a fresh <code>spec.restartRequest</code> (the caller does not
         * restart it). A stopped desktop moves at its next start; meanwhile the change is reported
         * as <code>pending</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param setVirtualDesktopTransportBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>>
                updateOrganizationVirtualMachineDesktopTransport(
                        final UUID organizationId,
                        final UUID instanceId,
                        final SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationVirtualMachineDesktopTransport(
                            organizationId,
                            instanceId,
                            setVirtualDesktopTransportBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
