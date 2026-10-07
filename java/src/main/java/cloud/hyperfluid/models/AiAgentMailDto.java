// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Mailbox configuration for the <code>mail</code> interface: one account used for both IMAP
 * (inbound) and SMTP (replies).
 *
 * <p>Every field below <code>mode</code> besides <code>display_name</code>/<code>allowed_senders
 * </code> is meaningful, and accepted, **only** in <code>External</code> mode (FR6): a <code>
 * Managed</code> payload need not — and, per <code>validate_mail</code>, must not — set them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentMailDto {
    @JsonProperty("allowed_senders")
    private List<String> allowedSenders;

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("from_address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fromAddress = JsonField.missing();

    @JsonProperty("imap_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imapHost = JsonField.missing();

    @JsonProperty("imap_port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> imapPort = JsonField.missing();

    @JsonProperty("mode")
    private AiAgentMailModeDto mode;

    @JsonProperty("password_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> passwordSecretId = JsonField.missing();

    @JsonProperty("smtp_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> smtpHost = JsonField.missing();

    @JsonProperty("smtp_port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> smtpPort = JsonField.missing();

    @JsonProperty("use_tls")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> useTls = JsonField.missing();

    @JsonProperty("username")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> username = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentMailDto() {}

    private AiAgentMailDto(Builder builder) {
        this.allowedSenders = Utils.copyList(builder.allowedSenders);
        this.displayName = builder.displayName;
        this.fromAddress = builder.fromAddress;
        this.imapHost = builder.imapHost;
        this.imapPort = builder.imapPort;
        this.mode = builder.mode;
        this.passwordSecretId = builder.passwordSecretId;
        this.smtpHost = builder.smtpHost;
        this.smtpPort = builder.smtpPort;
        this.useTls = builder.useTls;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentMailDto}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.allowedSenders = Utils.mutableList(allowedSenders);
        builder.displayName = displayName;
        builder.fromAddress = fromAddress;
        builder.imapHost = imapHost;
        builder.imapPort = imapPort;
        builder.mode = mode;
        builder.passwordSecretId = passwordSecretId;
        builder.smtpHost = smtpHost;
        builder.smtpPort = smtpPort;
        builder.useTls = useTls;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Senders the agent answers (substring/domain match against the parsed address). Empty = answer
     * everyone. Both modes.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedSenders() {
        return Optional.ofNullable(allowedSenders);
    }

    /**
     * Friendly name recipients see instead of the bare address (<code>
     * Support Assistant &lt;agent&#64;example.com&gt;</code>), so several agents sharing a domain
     * stay distinguishable. Omit to fall back to the agent's name. Printable single-line text, at
     * most 64 characters. Both modes.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * From address on replies (usually the mailbox address). External mode only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fromAddress() {
        return fromAddress.asOptional();
    }

    /**
     * IMAP server host (e.g. <code>ssl0.ovh.net</code>). External mode only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imapHost() {
        return imapHost.asOptional();
    }

    /**
     * IMAP port (993 for implicit TLS). External mode only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> imapPort() {
        return imapPort.asOptional();
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, empty when unset
     */
    public Optional<AiAgentMailModeDto> mode() {
        return Optional.ofNullable(mode);
    }

    /**
     * Id of a Passe Partout secret of type <code>plaintext</code> holding the mailbox password.
     * External mode only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> passwordSecretId() {
        return passwordSecretId.asOptional();
    }

    /**
     * SMTP server host (e.g. <code>ssl0.ovh.net</code>). External mode only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> smtpHost() {
        return smtpHost.asOptional();
    }

    /**
     * SMTP port (465 implicit TLS, 587 STARTTLS). External mode only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> smtpPort() {
        return smtpPort.asOptional();
    }

    /**
     * TLS on the mail connections; defaults to <code>true</code> when omitted. Disable only for
     * in-cluster dev servers. External mode only — a managed payload must leave it unset (managed
     * mode is always in-cluster plaintext), and an explicit value is rejected there like every
     * other external-only field rather than silently overridden.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> useTls() {
        return useTls.asOptional();
    }

    /**
     * Login for both IMAP and SMTP (usually the mailbox address). External mode only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> username() {
        return username.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AiAgentMailDto that = (AiAgentMailDto) o;
        return Objects.equals(allowedSenders, that.allowedSenders)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(fromAddress, that.fromAddress)
                && Objects.equals(imapHost, that.imapHost)
                && Objects.equals(imapPort, that.imapPort)
                && Objects.equals(mode, that.mode)
                && Objects.equals(passwordSecretId, that.passwordSecretId)
                && Objects.equals(smtpHost, that.smtpHost)
                && Objects.equals(smtpPort, that.smtpPort)
                && Objects.equals(useTls, that.useTls)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowedSenders,
                displayName,
                fromAddress,
                imapHost,
                imapPort,
                mode,
                passwordSecretId,
                smtpHost,
                smtpPort,
                useTls,
                username,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentMailDto{"
                + "allowedSenders="
                + allowedSenders
                + ", displayName="
                + displayName
                + ", fromAddress="
                + fromAddress
                + ", imapHost="
                + imapHost
                + ", imapPort="
                + imapPort
                + ", mode="
                + mode
                + ", passwordSecretId="
                + passwordSecretId
                + ", smtpHost="
                + smtpHost
                + ", smtpPort="
                + smtpPort
                + ", useTls="
                + useTls
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentMailDto}. */
    public static final class Builder {
        private List<String> allowedSenders;
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<String> fromAddress = JsonField.missing();
        private JsonField<String> imapHost = JsonField.missing();
        private JsonField<Integer> imapPort = JsonField.missing();
        private AiAgentMailModeDto mode;
        private JsonField<UUID> passwordSecretId = JsonField.missing();
        private JsonField<String> smtpHost = JsonField.missing();
        private JsonField<Integer> smtpPort = JsonField.missing();
        private JsonField<Boolean> useTls = JsonField.missing();
        private JsonField<String> username = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Senders the agent answers (substring/domain match against the parsed address). Empty =
         * answer everyone. Both modes.
         *
         * @param allowedSenders the value
         * @return this builder
         */
        public Builder allowedSenders(List<String> allowedSenders) {
            this.allowedSenders = Utils.mutableList(allowedSenders);
            return this;
        }

        /**
         * Adds an item to {@code allowed_senders}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedSendersItem(String item) {
            if (this.allowedSenders == null) {
                this.allowedSenders = new ArrayList<>();
            }
            this.allowedSenders.add(item);
            return this;
        }

        /**
         * Friendly name recipients see instead of the bare address (<code>
         * Support Assistant &lt;agent&#64;example.com&gt;</code>), so several agents sharing a
         * domain stay distinguishable. Omit to fall back to the agent's name. Printable single-line
         * text, at most 64 characters. Both modes.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * From address on replies (usually the mailbox address). External mode only.
         *
         * @param fromAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromAddress(String fromAddress) {
            this.fromAddress = JsonField.ofNullable(fromAddress);
            return this;
        }

        /**
         * IMAP server host (e.g. <code>ssl0.ovh.net</code>). External mode only.
         *
         * @param imapHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imapHost(String imapHost) {
            this.imapHost = JsonField.ofNullable(imapHost);
            return this;
        }

        /**
         * IMAP port (993 for implicit TLS). External mode only.
         *
         * @param imapPort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imapPort(Integer imapPort) {
            this.imapPort = JsonField.ofNullable(imapPort);
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(AiAgentMailModeDto mode) {
            this.mode = mode;
            return this;
        }

        /**
         * Id of a Passe Partout secret of type <code>plaintext</code> holding the mailbox password.
         * External mode only.
         *
         * @param passwordSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder passwordSecretId(UUID passwordSecretId) {
            this.passwordSecretId = JsonField.ofNullable(passwordSecretId);
            return this;
        }

        /**
         * SMTP server host (e.g. <code>ssl0.ovh.net</code>). External mode only.
         *
         * @param smtpHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder smtpHost(String smtpHost) {
            this.smtpHost = JsonField.ofNullable(smtpHost);
            return this;
        }

        /**
         * SMTP port (465 implicit TLS, 587 STARTTLS). External mode only.
         *
         * @param smtpPort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder smtpPort(Integer smtpPort) {
            this.smtpPort = JsonField.ofNullable(smtpPort);
            return this;
        }

        /**
         * TLS on the mail connections; defaults to <code>true</code> when omitted. Disable only for
         * in-cluster dev servers. External mode only — a managed payload must leave it unset
         * (managed mode is always in-cluster plaintext), and an explicit value is rejected there
         * like every other external-only field rather than silently overridden.
         *
         * @param useTls the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder useTls(Boolean useTls) {
            this.useTls = JsonField.ofNullable(useTls);
            return this;
        }

        /**
         * Login for both IMAP and SMTP (usually the mailbox address). External mode only.
         *
         * @param username the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder username(String username) {
            this.username = JsonField.ofNullable(username);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code AiAgentMailDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentMailDto build() {
            return new AiAgentMailDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentMailDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentMailDto fromJson(String json) {
        return Utils.parse(json, AiAgentMailDto.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
