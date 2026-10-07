// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * Audit payload for a break-glass bypass. One entry per authorized request that resolved via the
 * platform recovery subject.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AuthzBreakGlassUsedLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("resource_hrn")
    private String resourceHrn;

    @JsonProperty("subject")
    private String subject;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AuthzBreakGlassUsedLog() {}

    private AuthzBreakGlassUsedLog(Builder builder) {
        this.action = builder.action;
        this.resourceHrn = builder.resourceHrn;
        this.subject = builder.subject;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AuthzBreakGlassUsedLog}.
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
        builder.action = action;
        builder.resourceHrn = resourceHrn;
        builder.subject = subject;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The action that was allowed (<code>&lt;resource_type&gt;:&lt;action&gt;</code>).
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * Canonical HRN of the targeted resource.
     *
     * @return the value, never null
     */
    public String resourceHrn() {
        return Utils.required(resourceHrn, "resource_hrn");
    }

    /**
     * The break-glass subject that was used.
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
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
        AuthzBreakGlassUsedLog that = (AuthzBreakGlassUsedLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(resourceHrn, that.resourceHrn)
                && Objects.equals(subject, that.subject)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, resourceHrn, subject, additionalProperties);
    }

    @Override
    public String toString() {
        return "AuthzBreakGlassUsedLog{"
                + "action="
                + action
                + ", resourceHrn="
                + resourceHrn
                + ", subject="
                + subject
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AuthzBreakGlassUsedLog}. */
    public static final class Builder {
        private String action;
        private String resourceHrn;
        private String subject;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The action that was allowed (<code>&lt;resource_type&gt;:&lt;action&gt;</code>).
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * Canonical HRN of the targeted resource.
         *
         * @param resourceHrn the value
         * @return this builder
         */
        public Builder resourceHrn(String resourceHrn) {
            this.resourceHrn = resourceHrn;
            return this;
        }

        /**
         * The break-glass subject that was used.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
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
         * The {@code AuthzBreakGlassUsedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AuthzBreakGlassUsedLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(resourceHrn, "resource_hrn");
            Utils.checkRequired(subject, "subject");
            return new AuthzBreakGlassUsedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AuthzBreakGlassUsedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AuthzBreakGlassUsedLog fromJson(String json) {
        return Utils.parse(json, AuthzBreakGlassUsedLog.class);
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
