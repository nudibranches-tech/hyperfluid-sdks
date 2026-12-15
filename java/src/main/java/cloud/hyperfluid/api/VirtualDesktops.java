// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ListMyVirtualDesktopsResponse;
import cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionBody;
import cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionResponse;
import cloud.hyperfluid.models.OpenVirtualDesktopSessionResponse;
import cloud.hyperfluid.models.RenewVirtualDesktopBluewarpSessionResponse;
import cloud.hyperfluid.models.SetVirtualDesktopTransportBody;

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
     * @return the response body
     */
    public OpenVirtualDesktopBluewarpSessionResponse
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
     * @return the response body
     */
    public OpenVirtualDesktopBluewarpSessionResponse
            createOrganizationVirtualMachineBluewarpSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final OpenVirtualDesktopBluewarpSessionBody
                            openVirtualDesktopBluewarpSessionBody,
                    final RequestOptions requestOptions) {
        return exchangeCreateOrganizationVirtualMachineBluewarpSession(
                        organizationId,
                        instanceId,
                        openVirtualDesktopBluewarpSessionBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OpenVirtualDesktopBluewarpSessionResponse>
            exchangeCreateOrganizationVirtualMachineBluewarpSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final OpenVirtualDesktopBluewarpSessionBody
                            openVirtualDesktopBluewarpSessionBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(openVirtualDesktopBluewarpSessionBody, "body");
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
                        .addPathSegments("bluewarp-sessions")
                        .build();
        return client.call("POST", url)
                .json(openVirtualDesktopBluewarpSessionBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(OpenVirtualDesktopBluewarpSessionResponse.class);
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
     * @return the response body
     */
    public RenewVirtualDesktopBluewarpSessionResponse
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
     * @return the response body
     */
    public RenewVirtualDesktopBluewarpSessionResponse
            renewOrganizationVirtualMachineBluewarpSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final UUID sessionId,
                    final RequestOptions requestOptions) {
        return exchangeRenewOrganizationVirtualMachineBluewarpSession(
                        organizationId, instanceId, sessionId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RenewVirtualDesktopBluewarpSessionResponse>
            exchangeRenewOrganizationVirtualMachineBluewarpSession(
                    final UUID organizationId,
                    final UUID instanceId,
                    final UUID sessionId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("bluewarp-sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("renew")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "500", "503")
                .options(requestOptions)
                .returning(RenewVirtualDesktopBluewarpSessionResponse.class);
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
     */
    public void updateOrganizationVirtualMachineDesktopTransport(
            final UUID organizationId,
            final UUID instanceId,
            final SetVirtualDesktopTransportBody setVirtualDesktopTransportBody) {
        updateOrganizationVirtualMachineDesktopTransport(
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
     */
    public void updateOrganizationVirtualMachineDesktopTransport(
            final UUID organizationId,
            final UUID instanceId,
            final SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationVirtualMachineDesktopTransport(
                        organizationId, instanceId, setVirtualDesktopTransportBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationVirtualMachineDesktopTransport(
            final UUID organizationId,
            final UUID instanceId,
            final SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(setVirtualDesktopTransportBody, "body");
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
                        .addPathSegments("desktop-transport")
                        .build();
        return client.call("PUT", url)
                .json(setVirtualDesktopTransportBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500",
                        "503")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<OpenVirtualDesktopBluewarpSessionResponse>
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
         * @return the status, headers and body
         */
        public ApiResponse<OpenVirtualDesktopBluewarpSessionResponse>
                createOrganizationVirtualMachineBluewarpSession(
                        final UUID organizationId,
                        final UUID instanceId,
                        final OpenVirtualDesktopBluewarpSessionBody
                                openVirtualDesktopBluewarpSessionBody,
                        final RequestOptions requestOptions) {
            return VirtualDesktops.this
                    .exchangeCreateOrganizationVirtualMachineBluewarpSession(
                            organizationId,
                            instanceId,
                            openVirtualDesktopBluewarpSessionBody,
                            requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RenewVirtualDesktopBluewarpSessionResponse>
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
         * @return the status, headers and body
         */
        public ApiResponse<RenewVirtualDesktopBluewarpSessionResponse>
                renewOrganizationVirtualMachineBluewarpSession(
                        final UUID organizationId,
                        final UUID instanceId,
                        final UUID sessionId,
                        final RequestOptions requestOptions) {
            return VirtualDesktops.this
                    .exchangeRenewOrganizationVirtualMachineBluewarpSession(
                            organizationId, instanceId, sessionId, requestOptions)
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationVirtualMachineDesktopTransport(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationVirtualMachineDesktopTransport(
                final UUID organizationId,
                final UUID instanceId,
                final SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
                final RequestOptions requestOptions) {
            return VirtualDesktops.this
                    .exchangeUpdateOrganizationVirtualMachineDesktopTransport(
                            organizationId,
                            instanceId,
                            setVirtualDesktopTransportBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
