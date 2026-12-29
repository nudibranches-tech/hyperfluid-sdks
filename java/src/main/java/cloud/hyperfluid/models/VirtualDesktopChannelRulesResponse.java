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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The answer of <code>GET</code> and <code>PUT …/virtual-desktops/channel-rules</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualDesktopChannelRulesResponse {
    @JsonProperty("ceiling")
    private ChannelCeilingView ceiling;

    @JsonProperty("effective")
    private EffectiveChannelsView effective;

    @JsonProperty("revision")
    private Long revision;

    @JsonProperty("rule")
    private ChannelRuleView rule;

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    @JsonProperty("updated_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> updatedBy = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopChannelRulesResponse() {}

    private VirtualDesktopChannelRulesResponse(Builder builder) {
        this.ceiling = builder.ceiling;
        this.effective = builder.effective;
        this.revision = builder.revision;
        this.rule = builder.rule;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualDesktopChannelRulesResponse}.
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
        builder.ceiling = ceiling;
        builder.effective = effective;
        builder.revision = revision;
        builder.rule = rule;
        builder.updatedAt = updatedAt;
        builder.updatedBy = updatedBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ceiling} property.
     *
     * @return the value, never null
     */
    public ChannelCeilingView ceiling() {
        return Utils.required(ceiling, "ceiling");
    }

    /**
     * The {@code effective} property.
     *
     * @return the value, never null
     */
    public EffectiveChannelsView effective() {
        return Utils.required(effective, "effective");
    }

    /**
     * The stored rule's revision, which grows with every change: a <code>PUT</code> sends back the
     * one its form was loaded from. 0 when the organization has no stored rule.
     *
     * @return the value, never null
     */
    public Long revision() {
        return Utils.required(revision, "revision");
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public ChannelRuleView rule() {
        return Utils.required(rule, "rule");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return updatedAt.asOptional();
    }

    /**
     * <code>user:&lt;uuid&gt;</code> or <code>service_account:&lt;uuid&gt;</code>. Only for a
     * caller with <code>organization:update</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> updatedBy() {
        return updatedBy.asOptional();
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
        VirtualDesktopChannelRulesResponse that = (VirtualDesktopChannelRulesResponse) o;
        return Objects.equals(ceiling, that.ceiling)
                && Objects.equals(effective, that.effective)
                && Objects.equals(revision, that.revision)
                && Objects.equals(rule, that.rule)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(updatedBy, that.updatedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                ceiling, effective, revision, rule, updatedAt, updatedBy, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopChannelRulesResponse{"
                + "ceiling="
                + ceiling
                + ", effective="
                + effective
                + ", revision="
                + revision
                + ", rule="
                + rule
                + ", updatedAt="
                + updatedAt
                + ", updatedBy="
                + updatedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopChannelRulesResponse}. */
    public static final class Builder {
        private ChannelCeilingView ceiling;
        private EffectiveChannelsView effective;
        private Long revision;
        private ChannelRuleView rule;
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private JsonField<String> updatedBy = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ceiling} property.
         *
         * @param ceiling the value
         * @return this builder
         */
        public Builder ceiling(ChannelCeilingView ceiling) {
            this.ceiling = ceiling;
            return this;
        }

        /**
         * The {@code effective} property.
         *
         * @param effective the value
         * @return this builder
         */
        public Builder effective(EffectiveChannelsView effective) {
            this.effective = effective;
            return this;
        }

        /**
         * The stored rule's revision, which grows with every change: a <code>PUT</code> sends back
         * the one its form was loaded from. 0 when the organization has no stored rule.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(ChannelRuleView rule) {
            this.rule = rule;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
            return this;
        }

        /**
         * <code>user:&lt;uuid&gt;</code> or <code>service_account:&lt;uuid&gt;</code>. Only for a
         * caller with <code>organization:update</code>.
         *
         * @param updatedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = JsonField.ofNullable(updatedBy);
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
         * The {@code VirtualDesktopChannelRulesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualDesktopChannelRulesResponse build() {
            Utils.checkRequired(ceiling, "ceiling");
            Utils.checkRequired(effective, "effective");
            Utils.checkRequired(revision, "revision");
            Utils.checkRequired(rule, "rule");
            return new VirtualDesktopChannelRulesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualDesktopChannelRulesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualDesktopChannelRulesResponse fromJson(String json) {
        return Utils.parse(json, VirtualDesktopChannelRulesResponse.class);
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
