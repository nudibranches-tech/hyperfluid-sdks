// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ListMyVirtualDesktopsResponse;
import cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionBody;
import cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionResponse;
import cloud.hyperfluid.models.OptOutOfDesktopChannelsBody;
import cloud.hyperfluid.models.RenewVirtualDesktopBluewarpSessionResponse;
import cloud.hyperfluid.models.VirtualMachineDesktopResponse;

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

    private final VirtualDesktopsChannelRules channelRules;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VirtualDesktops(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.channelRules = new VirtualDesktopsChannelRules(client);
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
     * The {@code channel_rules} operations.
     *
     * @return the operations
     */
    public VirtualDesktopsChannelRules channelRules() {
        return channelRules;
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
     * <p>The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and is
     * verified by the desktop's host; there is no username and no password. Never cached.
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
     * <p>The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and is
     * verified by the desktop's host; there is no username and no password. Never cached.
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
     * <p>Runs the same checks as the creation of the session. The new token keeps the session, its
     * end and its host, and its rights can only narrow. A refusal answers its code, and the session
     * ends when its lease runs out.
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
     * <p>Runs the same checks as the creation of the session. The new token keeps the session, its
     * end and its host, and its rights can only narrow. A refusal answers its code, and the session
     * ends when its lease runs out.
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
     * Turns channels off on an existing desktop, for good. <code>{"clipboard": false}</code>,
     * <code>{"file_transfer": false}</code> (which also turns the shared folder off) or both. A
     * desktop can only turn a channel off: nothing turns it back on, whatever the organization's
     * channel rule says. The desktop does not restart; its next session gets the change, and a
     * running session at its next renewal, within about two minutes. Turning off what is already
     * off changes nothing and answers the same. Audited (<code>virtual_machine_change</code>,
     * action <code>desktop_channels_opted_out</code>) before it is made.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param optOutOfDesktopChannelsBody the request body
     * @return the response body
     */
    public VirtualMachineDesktopResponse updateOrganizationVirtualMachineDesktopChannels(
            final UUID organizationId,
            final UUID instanceId,
            final OptOutOfDesktopChannelsBody optOutOfDesktopChannelsBody) {
        return updateOrganizationVirtualMachineDesktopChannels(
                organizationId, instanceId, optOutOfDesktopChannelsBody, RequestOptions.none());
    }

    /**
     * Turns channels off on an existing desktop, for good. <code>{"clipboard": false}</code>,
     * <code>{"file_transfer": false}</code> (which also turns the shared folder off) or both. A
     * desktop can only turn a channel off: nothing turns it back on, whatever the organization's
     * channel rule says. The desktop does not restart; its next session gets the change, and a
     * running session at its next renewal, within about two minutes. Turning off what is already
     * off changes nothing and answers the same. Audited (<code>virtual_machine_change</code>,
     * action <code>desktop_channels_opted_out</code>) before it is made.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param optOutOfDesktopChannelsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VirtualMachineDesktopResponse updateOrganizationVirtualMachineDesktopChannels(
            final UUID organizationId,
            final UUID instanceId,
            final OptOutOfDesktopChannelsBody optOutOfDesktopChannelsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationVirtualMachineDesktopChannels(
                        organizationId, instanceId, optOutOfDesktopChannelsBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineDesktopResponse>
            exchangeUpdateOrganizationVirtualMachineDesktopChannels(
                    final UUID organizationId,
                    final UUID instanceId,
                    final OptOutOfDesktopChannelsBody optOutOfDesktopChannelsBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(optOutOfDesktopChannelsBody, "body");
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
                        .addPathSegments("desktop/channels")
                        .build();
        return client.call("PATCH", url)
                .json(optOutOfDesktopChannelsBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(VirtualMachineDesktopResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code channel_rules} operations.
         *
         * @return the operations
         */
        public VirtualDesktopsChannelRules.WithRawResponse channelRules() {
            return VirtualDesktops.this.channelRules.withRawResponse();
        }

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
         * <p>The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and
         * is verified by the desktop's host; there is no username and no password. Never cached.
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
         * <p>The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and
         * is verified by the desktop's host; there is no username and no password. Never cached.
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
         * <p>Runs the same checks as the creation of the session. The new token keeps the session,
         * its end and its host, and its rights can only narrow. A refusal answers its code, and the
         * session ends when its lease runs out.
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
         * <p>Runs the same checks as the creation of the session. The new token keeps the session,
         * its end and its host, and its rights can only narrow. A refusal answers its code, and the
         * session ends when its lease runs out.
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
         * Turns channels off on an existing desktop, for good. <code>{"clipboard": false}</code>,
         * <code>{"file_transfer": false}</code> (which also turns the shared folder off) or both. A
         * desktop can only turn a channel off: nothing turns it back on, whatever the
         * organization's channel rule says. The desktop does not restart; its next session gets the
         * change, and a running session at its next renewal, within about two minutes. Turning off
         * what is already off changes nothing and answers the same. Audited (<code>
         * virtual_machine_change</code>, action <code>desktop_channels_opted_out</code>) before it
         * is made.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param optOutOfDesktopChannelsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineDesktopResponse>
                updateOrganizationVirtualMachineDesktopChannels(
                        final UUID organizationId,
                        final UUID instanceId,
                        final OptOutOfDesktopChannelsBody optOutOfDesktopChannelsBody) {
            return updateOrganizationVirtualMachineDesktopChannels(
                    organizationId, instanceId, optOutOfDesktopChannelsBody, RequestOptions.none());
        }

        /**
         * Turns channels off on an existing desktop, for good. <code>{"clipboard": false}</code>,
         * <code>{"file_transfer": false}</code> (which also turns the shared folder off) or both. A
         * desktop can only turn a channel off: nothing turns it back on, whatever the
         * organization's channel rule says. The desktop does not restart; its next session gets the
         * change, and a running session at its next renewal, within about two minutes. Turning off
         * what is already off changes nothing and answers the same. Audited (<code>
         * virtual_machine_change</code>, action <code>desktop_channels_opted_out</code>) before it
         * is made.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param optOutOfDesktopChannelsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineDesktopResponse>
                updateOrganizationVirtualMachineDesktopChannels(
                        final UUID organizationId,
                        final UUID instanceId,
                        final OptOutOfDesktopChannelsBody optOutOfDesktopChannelsBody,
                        final RequestOptions requestOptions) {
            return VirtualDesktops.this
                    .exchangeUpdateOrganizationVirtualMachineDesktopChannels(
                            organizationId, instanceId, optOutOfDesktopChannelsBody, requestOptions)
                    .sendRaw();
        }
    }
}
