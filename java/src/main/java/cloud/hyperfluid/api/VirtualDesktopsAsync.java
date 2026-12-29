// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ListMyVirtualDesktopsResponse;
import cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionBody;
import cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionResponse;
import cloud.hyperfluid.models.OptOutOfDesktopChannelsBody;
import cloud.hyperfluid.models.RenewVirtualDesktopBluewarpSessionResponse;
import cloud.hyperfluid.models.VirtualMachineDesktopResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code virtual_desktops} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VirtualDesktopsAsync {
    private final VirtualDesktops sync;
    private final WithRawResponse withRawResponse;

    private final VirtualDesktopsChannelRulesAsync channelRules;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VirtualDesktopsAsync(VirtualDesktops sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.channelRules = new VirtualDesktopsChannelRulesAsync(sync.channelRules());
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
    public VirtualDesktopsChannelRulesAsync channelRules() {
        return channelRules;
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
     * <p>The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and is
     * verified by the desktop's host; there is no username and no password. Never cached.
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
     * <p>The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and is
     * verified by the desktop's host; there is no username and no password. Never cached.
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
     * <p>Runs the same checks as the creation of the session. The new token keeps the session, its
     * end and its host, and its rights can only narrow. A refusal answers its code, and the session
     * ends when its lease runs out.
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
     * <p>Runs the same checks as the creation of the session. The new token keeps the session, its
     * end and its host, and its rights can only narrow. A refusal answers its code, and the session
     * ends when its lease runs out.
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
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineDesktopResponse>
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
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineDesktopResponse>
            updateOrganizationVirtualMachineDesktopChannels(
                    final UUID organizationId,
                    final UUID instanceId,
                    final OptOutOfDesktopChannelsBody optOutOfDesktopChannelsBody,
                    final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationVirtualMachineDesktopChannels(
                        organizationId, instanceId, optOutOfDesktopChannelsBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code channel_rules} operations.
         *
         * @return the operations
         */
        public VirtualDesktopsChannelRulesAsync.WithRawResponse channelRules() {
            return VirtualDesktopsAsync.this.channelRules.withRawResponse();
        }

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
         * <p>The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and
         * is verified by the desktop's host; there is no username and no password. Never cached.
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
         * <p>The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and
         * is verified by the desktop's host; there is no username and no password. Never cached.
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
         * <p>Runs the same checks as the creation of the session. The new token keeps the session,
         * its end and its host, and its rights can only narrow. A refusal answers its code, and the
         * session ends when its lease runs out.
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
         * <p>Runs the same checks as the creation of the session. The new token keeps the session,
         * its end and its host, and its rights can only narrow. A refusal answers its code, and the
         * session ends when its lease runs out.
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineDesktopResponse>>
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineDesktopResponse>>
                updateOrganizationVirtualMachineDesktopChannels(
                        final UUID organizationId,
                        final UUID instanceId,
                        final OptOutOfDesktopChannelsBody optOutOfDesktopChannelsBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationVirtualMachineDesktopChannels(
                            organizationId, instanceId, optOutOfDesktopChannelsBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
