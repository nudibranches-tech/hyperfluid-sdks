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
import java.util.UUID;

/**
 * Audit payload for a change of an organization's virtual desktop channel rule. The actor is the
 * enclosing request's <code>oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualDesktopChannelRulesLog {
    @JsonProperty("actor")
    private String actor;

    @JsonProperty("after")
    private VirtualDesktopChannelRuleState after;

    @JsonProperty("before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualDesktopChannelRuleState> before = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("outcome")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualDesktopChannelRulesOutcome> outcome = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopChannelRulesLog() {}

    private VirtualDesktopChannelRulesLog(Builder builder) {
        this.actor = builder.actor;
        this.after = builder.after;
        this.before = builder.before;
        this.organizationId = builder.organizationId;
        this.outcome = builder.outcome;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualDesktopChannelRulesLog}.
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
        builder.actor = actor;
        builder.after = after;
        builder.before = before;
        builder.organizationId = organizationId;
        builder.outcome = outcome;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The caller as <code>user:&lt;uuid&gt;</code> or <code>service_account:&lt;uuid&gt;</code>.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code after} property.
     *
     * @return the value, never null
     */
    public VirtualDesktopChannelRuleState after() {
        return Utils.required(after, "after");
    }

    /**
     * The {@code before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VirtualDesktopChannelRuleState> before() {
        return before.asOptional();
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VirtualDesktopChannelRulesOutcome> outcome() {
        return outcome.asOptional();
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
        VirtualDesktopChannelRulesLog that = (VirtualDesktopChannelRulesLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(after, that.after)
                && Objects.equals(before, that.before)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actor, after, before, organizationId, outcome, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopChannelRulesLog{"
                + "actor="
                + actor
                + ", after="
                + after
                + ", before="
                + before
                + ", organizationId="
                + organizationId
                + ", outcome="
                + outcome
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopChannelRulesLog}. */
    public static final class Builder {
        private String actor;
        private VirtualDesktopChannelRuleState after;
        private JsonField<VirtualDesktopChannelRuleState> before = JsonField.missing();
        private UUID organizationId;
        private JsonField<VirtualDesktopChannelRulesOutcome> outcome = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The caller as <code>user:&lt;uuid&gt;</code> or <code>service_account:&lt;uuid&gt;</code>
         * .
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code after} property.
         *
         * @param after the value
         * @return this builder
         */
        public Builder after(VirtualDesktopChannelRuleState after) {
            this.after = after;
            return this;
        }

        /**
         * The {@code before} property.
         *
         * @param before the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder before(VirtualDesktopChannelRuleState before) {
            this.before = JsonField.ofNullable(before);
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outcome(VirtualDesktopChannelRulesOutcome outcome) {
            this.outcome = JsonField.ofNullable(outcome);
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
         * The {@code VirtualDesktopChannelRulesLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualDesktopChannelRulesLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(after, "after");
            Utils.checkRequired(organizationId, "organization_id");
            return new VirtualDesktopChannelRulesLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualDesktopChannelRulesLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualDesktopChannelRulesLog fromJson(String json) {
        return Utils.parse(json, VirtualDesktopChannelRulesLog.class);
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
