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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Managed agent-mail availability (ADR-0027 / PRD-006). Contract with the console wizard — keep
 * this exact shape: <code>enabled</code> is always present, <code>domain</code> is the platform
 * mail domain (e.g. <code>"agents.acme-cloud.eu"</code>) and <code>null</code> when managed mail is
 * disabled.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManagedMailConfigResponse {
    @JsonProperty("domain")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> domain = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedMailConfigResponse() {}

    private ManagedMailConfigResponse(Builder builder) {
        this.domain = builder.domain;
        this.enabled = builder.enabled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedMailConfigResponse}.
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
        builder.domain = domain;
        builder.enabled = enabled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Domain managed mailboxes are provisioned under. <code>null</code> iff <code>enabled</code> is
     * false.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> domain() {
        return domain.asOptional();
    }

    /**
     * True when the platform is configured for managed mailboxes (<code>HF_MAIL_DOMAIN</code> set
     * on the console).
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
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
        ManagedMailConfigResponse that = (ManagedMailConfigResponse) o;
        return Objects.equals(domain, that.domain)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(domain, enabled, additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedMailConfigResponse{"
                + "domain="
                + domain
                + ", enabled="
                + enabled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedMailConfigResponse}. */
    public static final class Builder {
        private JsonField<String> domain = JsonField.missing();
        private Boolean enabled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Domain managed mailboxes are provisioned under. <code>null</code> iff <code>enabled
         * </code> is false.
         *
         * @param domain the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder domain(String domain) {
            this.domain = JsonField.ofNullable(domain);
            return this;
        }

        /**
         * True when the platform is configured for managed mailboxes (<code>HF_MAIL_DOMAIN</code>
         * set on the console).
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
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
         * The {@code ManagedMailConfigResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedMailConfigResponse build() {
            Utils.checkRequired(enabled, "enabled");
            return new ManagedMailConfigResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedMailConfigResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedMailConfigResponse fromJson(String json) {
        return Utils.parse(json, ManagedMailConfigResponse.class);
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
