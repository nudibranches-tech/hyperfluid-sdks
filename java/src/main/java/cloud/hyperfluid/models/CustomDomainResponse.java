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

/**
 * Combined spec + status for one <code>customDomains[]</code> entry, returned to the UI.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomDomainResponse {
    @JsonProperty("certificate_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> certificateSecretName = JsonField.missing();

    @JsonProperty("fqdn")
    private String fqdn;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("observed_addresses")
    private List<String> observedAddresses;

    @JsonProperty("state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> state = JsonField.missing();

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> target = JsonField.missing();

    @JsonProperty("tls_mode")
    private String tlsMode;

    @JsonProperty("tls_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tlsSecretName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomDomainResponse() {}

    private CustomDomainResponse(Builder builder) {
        this.certificateSecretName = builder.certificateSecretName;
        this.fqdn = builder.fqdn;
        this.message = builder.message;
        this.observedAddresses = Utils.copyList(builder.observedAddresses);
        this.state = builder.state;
        this.target = builder.target;
        this.tlsMode = builder.tlsMode;
        this.tlsSecretName = builder.tlsSecretName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomDomainResponse}.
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
        builder.certificateSecretName = certificateSecretName;
        builder.fqdn = fqdn;
        builder.message = message;
        builder.observedAddresses = Utils.mutableList(observedAddresses);
        builder.state = state;
        builder.target = target;
        builder.tlsMode = tlsMode;
        builder.tlsSecretName = tlsSecretName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Live TLS Secret backing the route (either user-provided or cert-manager-issued).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> certificateSecretName() {
        return certificateSecretName.asOptional();
    }

    /**
     * The {@code fqdn} property.
     *
     * @return the value, never null
     */
    public String fqdn() {
        return Utils.required(fqdn, "fqdn");
    }

    /**
     * Operator-supplied explanation for every non-<code>ready</code> state.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Addresses this FQDN currently resolves to, as last observed by the operator. Populated when
     * the entry is stuck in <code>pendingDns</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> observedAddresses() {
        return Optional.ofNullable(observedAddresses);
    }

    /**
     * Per-domain lifecycle from <code>status.customDomains[]</code>. One of <code>
     * pendingVerification</code>, <code>conflict</code>, <code>pendingDns</code>, <code>
     * provisioning</code>, <code>ready</code>, <code>error</code>. <code>None</code> until the
     * operator has reconciled this entry.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> state() {
        return state.asOptional();
    }

    /**
     * IPv4 address the user must point this FQDN at with an <code>A</code> record.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> target() {
        return target.asOptional();
    }

    /**
     * <code>"acme"</code> or <code>"secret"</code>.
     *
     * @return the value, never null
     */
    public String tlsMode() {
        return Utils.required(tlsMode, "tls_mode");
    }

    /**
     * User-provided TLS Secret name when <code>tls_mode == "secret"</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tlsSecretName() {
        return tlsSecretName.asOptional();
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
        CustomDomainResponse that = (CustomDomainResponse) o;
        return Objects.equals(certificateSecretName, that.certificateSecretName)
                && Objects.equals(fqdn, that.fqdn)
                && Objects.equals(message, that.message)
                && Objects.equals(observedAddresses, that.observedAddresses)
                && Objects.equals(state, that.state)
                && Objects.equals(target, that.target)
                && Objects.equals(tlsMode, that.tlsMode)
                && Objects.equals(tlsSecretName, that.tlsSecretName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                certificateSecretName,
                fqdn,
                message,
                observedAddresses,
                state,
                target,
                tlsMode,
                tlsSecretName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomDomainResponse{"
                + "certificateSecretName="
                + certificateSecretName
                + ", fqdn="
                + fqdn
                + ", message="
                + message
                + ", observedAddresses="
                + observedAddresses
                + ", state="
                + state
                + ", target="
                + target
                + ", tlsMode="
                + tlsMode
                + ", tlsSecretName="
                + tlsSecretName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomDomainResponse}. */
    public static final class Builder {
        private JsonField<String> certificateSecretName = JsonField.missing();
        private String fqdn;
        private JsonField<String> message = JsonField.missing();
        private List<String> observedAddresses;
        private JsonField<String> state = JsonField.missing();
        private JsonField<String> target = JsonField.missing();
        private String tlsMode;
        private JsonField<String> tlsSecretName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Live TLS Secret backing the route (either user-provided or cert-manager-issued).
         *
         * @param certificateSecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder certificateSecretName(String certificateSecretName) {
            this.certificateSecretName = JsonField.ofNullable(certificateSecretName);
            return this;
        }

        /**
         * The {@code fqdn} property.
         *
         * @param fqdn the value
         * @return this builder
         */
        public Builder fqdn(String fqdn) {
            this.fqdn = fqdn;
            return this;
        }

        /**
         * Operator-supplied explanation for every non-<code>ready</code> state.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Addresses this FQDN currently resolves to, as last observed by the operator. Populated
         * when the entry is stuck in <code>pendingDns</code>.
         *
         * @param observedAddresses the value
         * @return this builder
         */
        public Builder observedAddresses(List<String> observedAddresses) {
            this.observedAddresses = Utils.mutableList(observedAddresses);
            return this;
        }

        /**
         * Adds an item to {@code observed_addresses}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addObservedAddressesItem(String item) {
            if (this.observedAddresses == null) {
                this.observedAddresses = new ArrayList<>();
            }
            this.observedAddresses.add(item);
            return this;
        }

        /**
         * Per-domain lifecycle from <code>status.customDomains[]</code>. One of <code>
         * pendingVerification</code>, <code>conflict</code>, <code>pendingDns</code>, <code>
         * provisioning</code>, <code>ready</code>, <code>error</code>. <code>None</code> until the
         * operator has reconciled this entry.
         *
         * @param state the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder state(String state) {
            this.state = JsonField.ofNullable(state);
            return this;
        }

        /**
         * IPv4 address the user must point this FQDN at with an <code>A</code> record.
         *
         * @param target the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder target(String target) {
            this.target = JsonField.ofNullable(target);
            return this;
        }

        /**
         * <code>"acme"</code> or <code>"secret"</code>.
         *
         * @param tlsMode the value
         * @return this builder
         */
        public Builder tlsMode(String tlsMode) {
            this.tlsMode = tlsMode;
            return this;
        }

        /**
         * User-provided TLS Secret name when <code>tls_mode == "secret"</code>.
         *
         * @param tlsSecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tlsSecretName(String tlsSecretName) {
            this.tlsSecretName = JsonField.ofNullable(tlsSecretName);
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
         * The {@code CustomDomainResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomDomainResponse build() {
            Utils.checkRequired(fqdn, "fqdn");
            Utils.checkRequired(tlsMode, "tls_mode");
            return new CustomDomainResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomDomainResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomDomainResponse fromJson(String json) {
        return Utils.parse(json, CustomDomainResponse.class);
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
